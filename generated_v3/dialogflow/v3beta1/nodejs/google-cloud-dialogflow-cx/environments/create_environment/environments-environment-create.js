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

// [START dialogflow_v3beta1_environments_environment_create]
'use strict';

const {AgentsClient, EnvironmentsClient, VersionsClient} =
  require('@google-cloud/dialogflow-cx').v3beta1;

const client = new EnvironmentsClient();

/**
 * Use the createEnvironment method
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud location ID (for example, 'us-central1' or 'global').
 * @param {string} agentId - The server-generated ID of the Dialogflow CX agent (for example, '12345678-abcd-ef01-2345-6789abcdef01'). Read from an existing agent via ListAgents or GetAgent.
 */
async function createEnvironment(projectId, locationId, agentId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/agents/${agentId}`;

    // Regional endpoints must be specified for locations other than 'global'.
    const clientOptions =
      locationId && locationId !== 'global'
        ? {apiEndpoint: `${locationId}-dialogflow.googleapis.com`}
        : {};

    const agentsClient = new AgentsClient(clientOptions);
    const versionsClient = new VersionsClient(clientOptions);
    const environmentsClient =
      locationId && locationId !== 'global'
        ? new EnvironmentsClient(clientOptions)
        : client;

    const [agent] = await agentsClient.getAgent({name: parent});
    const [versions] = await versionsClient.listVersions({
      parent: agent.startFlow,
    });

    const environment = {
      displayName: 'Development',
      description: 'Development environment',
      ...(versions.length > 0 && {
        versionConfigs: [{version: versions[0].name}],
      }),
    };

    // CreateEnvironment initiates a long-running operation.
    const [operation] = await environmentsClient.createEnvironment({
      parent,
      environment,
    });

    // Wait for the long-running operation to complete.
    const [response] = await operation.promise();

    console.log(`Created environment: ${response.name}`);
    console.log(`Display name: ${response.displayName}`);
  } catch (err) {
    console.error(
      `error: createEnvironment failed (projectId=${projectId}, locationId=${locationId}, agentId=${agentId}): ${err.message}`,
    );
    throw err;
  }
}

module.exports = { createEnvironment };
// [END dialogflow_v3beta1_environments_environment_create]