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

// [START dialogflow_v3beta1_environments_lookup_environment_history]

const {EnvironmentsClient} = require('@google-cloud/dialogflow-cx');
const {status} = require('@grpc/grpc-js');

/**
 * Looks up the history of configurations for a Dialogflow CX environment.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or 'global' where the Dialogflow CX agent is located.
 * @param {string} agentId - The unique identifier of the Dialogflow CX agent.
 * @param {string} environmentId - The unique identifier of the Dialogflow CX environment.
 */
async function lookupEnvironmentHistory(projectId, locationId, agentId, environmentId) {
  try {
    // Configure regional endpoint for locations other than global
    const clientOptions = {};
    if (locationId && locationId !== 'global') {
      clientOptions.apiEndpoint = `${locationId}-dialogflow.googleapis.com`;
    }
    const client = new EnvironmentsClient(clientOptions);

    const name = `projects/${projectId}/locations/${locationId}/agents/${agentId}/environments/${environmentId}`;

    const request = {
      name,
    };

    // Retrieve the historical configuration versions for the environment
    const [environments] = await client.lookupEnvironmentHistory(request);

    console.log(`Lookup environment history succeeded for: ${name}`);
    for (const environment of environments) {
      console.log(`Environment: ${environment.name}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(
        `Error: Check that the credentials have required permissions: ${err.message}`
      );
    } else {
      console.error(
        `Error: LookupEnvironmentHistory request failed for environment ${environmentId} in agent ${agentId}, location ${locationId}, project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END dialogflow_v3beta1_environments_lookup_environment_history]

module.exports = { lookupEnvironmentHistory };