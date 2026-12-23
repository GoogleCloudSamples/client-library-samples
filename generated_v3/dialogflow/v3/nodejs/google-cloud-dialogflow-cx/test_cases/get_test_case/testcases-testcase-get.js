/**
 * Copyright 2026 Google LLC
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

'use strict';

// [START dialogflow_v3_testcases_testcase_get]

const {TestCasesClient} = require('@google-cloud/dialogflow-cx');
const {status} = require('@grpc/grpc-js');

const client = new TestCasesClient();

/**
 * Use the getTestCase method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location of the Dialogflow CX agent (for example, 'global' or 'us-central1').
 * @param {string} agentId - The unique identifier of the Dialogflow CX agent. This is server-generated; obtain it from an existing agent or by listing agents.
 * @param {string} testCaseId - The unique identifier of the test case. This is server-generated; obtain it from an existing test case or by creating one.
 */
async function getTestCase(projectId, locationId, agentId, testCaseId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/agents/${agentId}/testCases/${testCaseId}`;

    const [testCase] = await client.getTestCase({name});

    console.log(`Test case display name: ${testCase.displayName}`);
    console.log(`Test case resource name: ${testCase.name}`);
    return testCase;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: GetTestCase request failed for test case ${testCaseId} in agent ${agentId}, location ${locationId}, project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END dialogflow_v3_testcases_testcase_get]

module.exports = { getTestCase };