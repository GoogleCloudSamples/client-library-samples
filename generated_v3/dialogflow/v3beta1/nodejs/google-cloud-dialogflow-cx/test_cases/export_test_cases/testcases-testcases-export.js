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

// [START dialogflow_v3beta1_testcases_export_test_cases]

const {TestCasesClient} = require('@google-cloud/dialogflow-cx');
const {status} = require('@grpc/grpc-js');

const client = new TestCasesClient();

/**
 * Use the exportTestCases method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the Dialogflow agent is located.
 * @param {string} agentId - The unique identifier of the Dialogflow CX agent. This is a server-generated ID; obtain it from an existing agent.
 * @param {string} gcsUri - The Google Cloud Storage URI where exported test cases will be written, formatted as a 'gs://' URI to an object.
 */
async function exportTestCases(projectId, locationId, agentId, gcsUri) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/agents/${agentId}`;

    const request = {
      parent,
      gcsUri,
      dataFormat: 'JSON',
    };

    const [operation] = await client.exportTestCases(request);
    const [response] = await operation.promise();

    console.log(`Exported test cases to: ${response.gcsUri || gcsUri}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the agent exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: ExportTestCases request failed for agent ${agentId} in project ${projectId} and location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END dialogflow_v3beta1_testcases_export_test_cases]

module.exports = { exportTestCases };