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

// [START dialogflow_v3beta1_testcases_testcases_batchdelete]

const {TestCasesClient} = require('@google-cloud/dialogflow-cx');
const {status} = require('@grpc/grpc-js');

/**
 * Deletes a batch of test cases for a Dialogflow CX agent.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the Dialogflow CX agent is located.
 * @param {string} agentId - The server-generated ID of the Dialogflow CX agent.
 * @param {string} testCaseId - The server-generated ID of the test case to delete.
 */
async function batchDeleteTestCases(projectId, locationId, agentId, testCaseId) {
  try {
    const names = [
      `projects/${projectId}/locations/${locationId}/agents/${agentId}/testCases/${testCaseId}`,
    ];
    const parent = `projects/${projectId}/locations/${locationId}/agents/${agentId}`;

    const clientOptions = {};
    if (locationId && locationId !== 'global') {
      clientOptions.apiEndpoint = `${locationId}-dialogflow.googleapis.com`;
    }
    const client = new TestCasesClient(clientOptions);

    const request = {
      parent,
      names,
    };

    await client.batchDeleteTestCases(request);
    console.log(`Deleted test case: ${testCaseId}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(
        `Error: Verify that the arguments match the expected format and values: ${err.message}`
      );
    } else {
      console.error(
        `Error: BatchDeleteTestCases request failed for test case ${testCaseId} under agent ${agentId} in project ${projectId} and location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END dialogflow_v3beta1_testcases_testcases_batchdelete]

module.exports = { batchDeleteTestCases };