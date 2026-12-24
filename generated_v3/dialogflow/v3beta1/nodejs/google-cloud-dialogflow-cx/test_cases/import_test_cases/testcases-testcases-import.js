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

// [START dialogflow_v3beta1_testcases_import_test_cases]
'use strict';

const {TestCasesClient} = require('@google-cloud/dialogflow-cx').v3beta1;

/**
 * Imports test cases from a Cloud Storage URI into a Dialogflow CX agent.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} agentId - The ID of the Dialogflow CX agent to import test cases to (for example, '12345678-1234-1234-1234-1234567890ab'). Read from an existing agent.
 * @param {string} gcsUri - The Google Cloud Storage URI containing the exported test cases to import (for example, 'gs://example-bucket/test-cases.blob').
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

    const [operation] = await client.importTestCases(request);
    const [response] = await operation.promise();

    console.log('Import operation completed successfully.');
    if (response.names && response.names.length > 0) {
      console.log(`Imported ${response.names.length} test cases:`);
      for (const name of response.names) {
        console.log(` - ${name}`);
      }
    }
  } catch (err) {
    console.error(
      `error: importTestCases failed for project=${projectId} location=${locationId} agent=${agentId} gcsUri=${gcsUri}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { importTestCases };
// [END dialogflow_v3beta1_testcases_import_test_cases]