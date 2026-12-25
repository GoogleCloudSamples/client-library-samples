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

// [START dialogflow_v3_testcases_run_test_case]

const {TestCasesClient} = require('@google-cloud/dialogflow-cx');
const {status} = require('@grpc/grpc-js');

const client = new TestCasesClient();

/**
 * Use the runTestCase method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or location where the Dialogflow CX agent resides (for example, 'global' or 'us-central1').
 * @param {string} agentId - The server-generated ID of the Dialogflow CX agent. Read the ID from an existing agent.
 * @param {string} testCaseId - The server-generated ID of the test case. Read the ID from an existing test case.
 */
async function runTestCase(projectId, locationId, agentId, testCaseId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/agents/${agentId}/testCases/${testCaseId}`;

    const request = {
      name,
    };

    // Initiates the long-running operation to run the test case.
    const [operation] = await client.runTestCase(request);
    // Waits for the operation to complete.
    const [response] = await operation.promise();

    console.log(`Test case run completed with result: ${response.result.testResult}`);
    console.log(`Result resource name: ${response.result.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
      return;
    }
    console.error(
      `Error: RunTestCase request failed for test case ${testCaseId} in agent ${agentId}, location ${locationId}, project ${projectId}: ${err.message}`
    );
  }
}

// [END dialogflow_v3_testcases_run_test_case]

module.exports = { runTestCase };