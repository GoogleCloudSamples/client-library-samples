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

// [START dialogflow_v3beta1_testcases_testcase_create]

const {TestCasesClient} = require('@google-cloud/dialogflow-cx');
const {status} = require('@grpc/grpc-js');

/**
 * Creates a test case for a Dialogflow CX agent.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the agent is located.
 * @param {string} agentId - The server-generated ID of the Dialogflow CX agent.
 */
async function createTestCase(projectId, locationId, agentId) {
  const client = new TestCasesClient({
    apiEndpoint:
      locationId === 'global'
        ? 'dialogflow.googleapis.com'
        : `${locationId}-dialogflow.googleapis.com`,
  });

  try {
    const parent = `projects/${projectId}/locations/${locationId}/agents/${agentId}`;
    const testCase = {
      displayName: 'example-test-case',
    };

    const [response] = await client.createTestCase({
      parent,
      testCase,
    });

    console.log(`Created test case: ${response.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the agent exists and the identifier is correct: ${err.message}`
      );
    } else if (err.code === status.ALREADY_EXISTS) {
      console.error(
        `Error: Verify that the test case display name is unique: ${err.message}`
      );
    } else {
      console.error(
        `Error: CreateTestCase request failed for agent ${agentId} in location ${locationId} and project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END dialogflow_v3beta1_testcases_testcase_create]

module.exports = { createTestCase };