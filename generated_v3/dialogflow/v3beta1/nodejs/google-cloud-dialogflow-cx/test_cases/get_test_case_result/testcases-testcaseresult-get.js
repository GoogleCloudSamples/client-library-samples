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

// [START dialogflow_v3beta1_testcases_testcaseresult_get]

const {TestCasesClient} = require('@google-cloud/dialogflow-cx');
const {status} = require('@grpc/grpc-js');

const client = new TestCasesClient();

/**
 * Use the getTestCaseResult method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location where the Dialogflow CX agent is hosted, such as 'global' or a regional location.
 * @param {string} agentId - The server-generated ID of the Dialogflow CX agent. Read this from an existing agent.
 * @param {string} testCaseId - The server-generated ID of the test case. Read this from an existing test case.
 * @param {string} testCaseResultId - The server-generated ID of the test case result. Read this from an existing test case result or test run response.
 */
async function getTestCaseResult(projectId, locationId, agentId, testCaseId, testCaseResultId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/agents/${agentId}/testCases/${testCaseId}/results/${testCaseResultId}`;

    const [response] = await client.getTestCaseResult({name});

    console.log(`Test case result: ${response.name}`);
    console.log(`Test result status: ${response.testResult}`);
    return response;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: GetTestCaseResult request failed for test case result ${testCaseResultId} in project ${projectId} and location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END dialogflow_v3beta1_testcases_testcaseresult_get]

module.exports = { getTestCaseResult };