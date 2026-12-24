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

// [START dialogflow_v3beta1_testcases_testcase_update]
'use strict';

const {v3beta1} = require('@google-cloud/dialogflow-cx');
const {status} = require('@grpc/grpc-js');

const {TestCasesClient} = v3beta1;

/**
 * Updates the display name of a Dialogflow CX test case.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Dialogflow CX location ID (for example, 'global' or 'us-central1').
 * @param {string} agentId - The ID of the Dialogflow CX agent containing the test case.
 * @param {string} testCaseId - The ID of the test case to update.
 */
async function updateTestCase(projectId, locationId, agentId, testCaseId) {
  const clientOptions = {};
  if (locationId !== 'global') {
    clientOptions.apiEndpoint = locationId + '-dialogflow.googleapis.com';
  }
  const client = new TestCasesClient(clientOptions);

  try {
    const testCase = {
      name: `projects/${projectId}/locations/${locationId}/agents/${agentId}/testCases/${testCaseId}`,
      displayName: 'Updated Test Case',
    };
    const updateMask = {
      paths: ['display_name'],
    };

    const request = {
      testCase,
      updateMask,
    };

    const [response] = await client.updateTestCase(request);
    console.log(`Updated test case: ${response.name}`);
    console.log(`Updated display name: ${response.displayName}`);
    if (response.creationTime && response.creationTime.seconds) {
      console.log(`Creation time: ${new Date(Number(response.creationTime.seconds) * 1000).toISOString()}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: test case not found (project=${projectId}, location=${locationId}, agent=${agentId}, testCase=${testCaseId}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: invalid argument (project=${projectId}, location=${locationId}, agent=${agentId}, testCase=${testCaseId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied (project=${projectId}, location=${locationId}, agent=${agentId}, testCase=${testCaseId}): ${err.message}`);
    } else {
      console.error(`error: failed to update test case (project=${projectId}, location=${locationId}, agent=${agentId}, testCase=${testCaseId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { updateTestCase };
// [END dialogflow_v3beta1_testcases_testcase_update]