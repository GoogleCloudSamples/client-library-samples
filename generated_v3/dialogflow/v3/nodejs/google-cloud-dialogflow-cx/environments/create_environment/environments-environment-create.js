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

// [START dialogflow_v3_environments_environment_create]

const {EnvironmentsClient, VersionsClient} = require('@google-cloud/dialogflow-cx');
const {status} = require('@grpc/grpc-js');

/**
 * Creates an environment for a Dialogflow CX agent.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or location of the agent (for example, 'global' or 'us-central1').
 * @param {string} agentId - The server-generated ID of the Dialogflow CX agent.
 */
async function createEnvironment(projectId, locationId, agentId) {
  try {
    const clientOptions = {};
    if (locationId && locationId !== 'global') {
      clientOptions.apiEndpoint = `${locationId}-dialogflow.googleapis.com`;
    }
    const environmentsClient = new EnvironmentsClient(clientOptions);
    const versionsClient = new VersionsClient(clientOptions);

    const parent = `projects/${projectId}/locations/${locationId}/agents/${agentId}`;
    const startFlow = `${parent}/flows/00000000-0000-0000-0000-000000000000`;

    const [existingVersions] = await versionsClient.listVersions({
      parent: startFlow,
    });

    let versionName;
    if (existingVersions.length > 0) {
      versionName = existingVersions[0].name;
    } else {
      const [versionOperation] = await versionsClient.createVersion({
        parent: startFlow,
        version: {
          displayName: 'Initial Version',
        },
      });
      const [createdVersion] = await versionOperation.promise();
      versionName = createdVersion.name;
    }

    const environment = {
      displayName: 'development',
      description: 'Development environment',
      versionConfigs: [
        {
          version: versionName,
        },
      ],
    };

    const request = {
      parent,
      environment,
    };

    const [operation] = await environmentsClient.createEnvironment(request);
    const [response] = await operation.promise();

    console.log(`Created environment: ${response.name}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(
        `Error: Specify a different identifier or update the existing configuration: ${err.message}`
      );
    } else if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(
        `Error: Verify that the environment configuration and flow versions are valid: ${err.message}`
      );
    } else {
      console.error(
        `Error: CreateEnvironment request failed for agent ${agentId} in project ${projectId} and location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END dialogflow_v3_environments_environment_create]

module.exports = { createEnvironment };