const {
  initializeTestEnvironment,
  assertFails,
  assertSucceeds,
} = require("@firebase/rules-unit-testing");
const { test, before, after, beforeEach } = require("node:test");
const fs = require("node:fs");

let testEnv;
const PROJECT_ID = process.env.GCP_PROJECT || "demo-no-project";
const RAVISH_UID = "ravish_yadav_2028";
const OTHER_UID = "other_student_999";

const [emulatorHost, emulatorPortStr] = (process.env.FIRESTORE_EMULATOR_HOST || "127.0.0.1:8085").split(":");
const emulatorPort = parseInt(emulatorPortStr, 10);

before(async () => {
  const rules = fs.readFileSync("./firestore.rules", "utf8");
  testEnv = await initializeTestEnvironment({
    projectId: PROJECT_ID,
    firestore: {
      rules,
      host: emulatorHost,
      port: emulatorPort,
    },
  });
});

after(async () => {
  if (testEnv) {
    await testEnv.cleanup();
  }
});

beforeEach(async () => {
  if (testEnv) {
    await testEnv.clearFirestore();
  }
});

test("Unauthenticated user: denied across all collections", async () => {
  const unauthDb = testEnv.unauthenticatedContext().firestore();
  await assertFails(unauthDb.collection("users").doc(RAVISH_UID).get());
  await assertFails(unauthDb.collection("users").doc(RAVISH_UID).collection("tasks").get());
  await assertFails(unauthDb.collection("users").doc(RAVISH_UID).collection("testAttempts").get());
  await assertFails(unauthDb.collection("users").doc(RAVISH_UID).collection("chapterProgress").get());
});

test("UserProfile: owner create, partial update, cross-user & ghost-field rejection", async () => {
  const ravishDb = testEnv.authenticatedContext(RAVISH_UID).firestore();
  const otherDb = testEnv.authenticatedContext(OTHER_UID).firestore();
  const past = new Date(Date.now() - 5000);

  await assertSucceeds(
    ravishDb.collection("users").doc(RAVISH_UID).set({
      userId: RAVISH_UID,
      commanderName: "Ravish Yadav",
      stream: "PCM",
      targetYear: 2028,
      xp: 120,
      streakDays: 3,
      lastActiveDate: "2026-12-13",
      tasksCompletedCount: 2,
      testsTakenCount: 1,
      unlockedBadges: ["cadet_init"],
      createdAt: past,
      updatedAt: past,
    })
  );

  await assertSucceeds(
    ravishDb.collection("users").doc(RAVISH_UID).update({
      xp: 220,
      tasksCompletedCount: 3,
      updatedAt: new Date(Date.now() - 1000),
    })
  );

  // Reject immutable createdAt change
  await assertFails(
    ravishDb.collection("users").doc(RAVISH_UID).update({
      createdAt: new Date(Date.now() - 1000),
      updatedAt: new Date(Date.now() - 1000),
    })
  );

  // Reject ghost field
  await assertFails(
    ravishDb.collection("users").doc(RAVISH_UID).update({
      isAdmin: true,
      updatedAt: new Date(Date.now() - 1000),
    })
  );

  // Reject cross-user read/write
  await assertFails(otherDb.collection("users").doc(RAVISH_UID).get());
  await assertFails(otherDb.collection("users").doc(RAVISH_UID).update({ xp: 99999 }));
});

test("DailyTask: Kotlin create, update, list, delete, and @DocumentId id rejection", async () => {
  const ravishDb = testEnv.authenticatedContext(RAVISH_UID).firestore();
  const otherDb = testEnv.authenticatedContext(OTHER_UID).firestore();
  const past = new Date(Date.now() - 5000);

  await assertSucceeds(
    ravishDb.collection("users").doc(RAVISH_UID).collection("tasks").doc("task_phy_01").set({
      userId: RAVISH_UID,
      title: "Solve 30 Rotational Mechanics PYQs",
      subject: "PHYSICS",
      classLevel: "CLASS_11",
      chapterName: "Rotational Motion",
      priority: "HIGH",
      targetDate: "2026-12-13",
      durationMinutes: 90,
      xpReward: 75,
      completed: false,
      pinnedToHome: true,
      createdAt: past,
      updatedAt: past,
    })
  );

  await assertSucceeds(
    ravishDb.collection("users").doc(RAVISH_UID).collection("tasks").doc("task_phy_01").update({
      completed: true,
      updatedAt: new Date(Date.now() - 1000),
    })
  );

  await assertSucceeds(
    ravishDb.collection("users").doc(RAVISH_UID).collection("tasks").get()
  );

  // Reject @DocumentId "id" key in map
  await assertFails(
    ravishDb.collection("users").doc(RAVISH_UID).collection("tasks").doc("task_bad").set({
      id: "task_bad",
      userId: RAVISH_UID,
      title: "Invalid",
      subject: "PHYSICS",
      classLevel: "CLASS_11",
      chapterName: "Kinematics",
      priority: "HIGH",
      targetDate: "2026-12-13",
      durationMinutes: 45,
      xpReward: 50,
      completed: false,
      pinnedToHome: true,
      createdAt: past,
      updatedAt: past,
    })
  );

  // Reject cross-user list/delete
  await assertFails(otherDb.collection("users").doc(RAVISH_UID).collection("tasks").get());
  await assertFails(otherDb.collection("users").doc(RAVISH_UID).collection("tasks").doc("task_phy_01").delete());
});

test("TestAttempt & ChapterProgress: create, update, list, and isolation", async () => {
  const ravishDb = testEnv.authenticatedContext(RAVISH_UID).firestore();
  const otherDb = testEnv.authenticatedContext(OTHER_UID).firestore();
  const past = new Date(Date.now() - 5000);

  await assertSucceeds(
    ravishDb.collection("users").doc(RAVISH_UID).collection("testAttempts").doc("attempt_01").set({
      userId: RAVISH_UID,
      level: "ADVANCED",
      subject: "MATHEMATICS",
      classLevel: "CLASS_12",
      score: 36,
      maxScore: 40,
      correctCount: 9,
      wrongCount: 0,
      totalQuestions: 10,
      xpEarned: 250,
      durationSeconds: 720,
      createdAt: past,
      updatedAt: past,
    })
  );

  await assertSucceeds(
    ravishDb.collection("users").doc(RAVISH_UID).collection("chapterProgress").doc("phy_11_kinematics").set({
      userId: RAVISH_UID,
      chapterId: "phy_11_kinematics",
      subject: "PHYSICS",
      classLevel: "CLASS_11",
      masteryPercent: 60,
      notesRead: true,
      bookmarked: true,
      revisionCount: 1,
      createdAt: past,
      updatedAt: past,
    })
  );

  await assertSucceeds(
    ravishDb.collection("users").doc(RAVISH_UID).collection("chapterProgress").doc("phy_11_kinematics").update({
      masteryPercent: 85,
      revisionCount: 2,
      updatedAt: new Date(Date.now() - 1000),
    })
  );

  await assertFails(
    otherDb.collection("users").doc(RAVISH_UID).collection("testAttempts").get()
  );
  await assertFails(
    otherDb.collection("users").doc(RAVISH_UID).collection("chapterProgress").get()
  );
});
