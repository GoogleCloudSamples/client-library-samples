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

// [START dialogflow_v3_environments_continuoustestresults_list]
'use strict';

const {EnvironmentsClient} = require('@google-cloud/dialogflow-cx');
const {status} = require('@grpc/grpc-js');

/**
 * Lists continuous test results for a Dialogflow CX environment.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the Dialogflow CX agent is located (for example, 'global' or 'us-central1').
 * @param {string} agentId - The server-generated ID of the Dialogflow CX agent (for example, a UUID retrieved from Agents.ListAgents).
 * @param {string} environmentId - The ID of the environment (for example, 'draft' or a server-generated environment UUID from Environments.ListEnvironments).
 */
async function listContinuousTestResults(projectId, locationId, agentId, environmentId) {
  const clientOptions =
    locationId && locationId !== 'global'
      ? {apiEndpoint: `${locationId}-dialogflow.googleapis.com`}
      : {};
  const client = new EnvironmentsClient(clientOptions);

  try {
    const parent = `projects/${projectId}/locations/${locationId}/agents/${agentId}/environments/${environmentId}`;

    const request = {
      parent,
    };

    const [testResults] = await client.listContinuousTestResults(request);

    console.log(`Continuous test results for environment ${environmentId}:`);
    for (const testResult of testResults) {
      console.log(`- Result Name: ${testResult.name}`);
      console.log(`  Test Outcome: ${testResult.result}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `error: Environment resource not found for project=${projectId}, location=${locationId}, agent=${agentId}, environment=${environmentId}: ${err.message}`
      );
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(
        `error: Permission denied for project=${projectId}, location=${locationId}, agent=${agentId}, environment=${environmentId}: ${err.message}`
      );
    } else {
      console.error(
        `error: Failed to list continuous test results for project=${projectId}, location=${locationId}, agent=${agentId}, environment=${environmentId}: ${err.message}`
      );
    }
    throw err;
  }
}

module.exports = { listContinuousTestResults };
// [END dialogflow_v3_environments_continuoustestresults_list]