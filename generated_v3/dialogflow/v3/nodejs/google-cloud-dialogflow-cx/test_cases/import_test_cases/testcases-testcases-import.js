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

// [START dialogflow_v3_testcases_import_test_cases]
'use strict';

const {TestCasesClient} = require('@google-cloud/dialogflow-cx');
const {status} = require('@grpc/grpc-js');

/**
 * Imports test cases from Google Cloud Storage into a Dialogflow CX agent.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region where the Dialogflow CX agent is located (for example, 'global' or 'us-central1').
 * @param {string} agentId - ID of the Agent (for example, 'example-agent-id').
 * @param {string} gcsUri - The Google Cloud Storage URI to import test cases from (for example, 'gs://example-bucket/cases.json').
 */
async function importTestCases(projectId, locationId, agentId, gcsUri) {
  const clientOptions =
    locationId && locationId !== 'global'
      ? {apiEndpoint: `${locationId}-dialogflow.googleapis.com`}
      : {};
  const client = new TestCasesClient(clientOptions);

  try {
    const parent = `projects/${projectId}/locations/${locationId}/agents/${agentId}`;

    const request = {
      parent,
      gcsUri,
    };

    // ImportTestCases is a long-running operation; initiate the import request.
    const [operation] = await client.importTestCases(request);

    // Wait for the long-running operation to finish.
    const [response] = await operation.promise();

    if (response.names && response.names.length > 0) {
      console.log(`Imported ${response.names.length} test case(s):`);
      for (const name of response.names) {
        console.log(name);
      }
    } else {
      console.log('No test cases imported.');
    }
  } catch (err) {
    if (err.code !== undefined && Object.values(status).includes(err.code)) {
      console.error(
        `error: importTestCases failed (project=${projectId}, location=${locationId}, agent=${agentId}, gcsUri=${gcsUri}, code=${err.code}): ${err.message}`
      );
    }
    throw err;
  }
}

module.exports = { importTestCases };
// [END dialogflow_v3_testcases_import_test_cases]