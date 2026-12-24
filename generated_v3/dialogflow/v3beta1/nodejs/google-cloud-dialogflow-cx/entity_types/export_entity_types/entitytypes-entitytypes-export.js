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

// [START dialogflow_v3beta1_entitytypes_export_entity_types]
'use strict';

const {EntityTypesClient} = require('@google-cloud/dialogflow-cx').v3beta1;
const {status} = require('@grpc/grpc-js');

/**
 * Export entity types from a Dialogflow CX agent.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1').
 * @param {string} agentId - The server-generated ID of the agent to export entity types from (for example, 'example-agent-id').
 * @param {string} entityTypeId - The server-generated ID of the entity type to export (for example, 'example-entitytype-id').
 */
async function exportEntityTypes(projectId, locationId, agentId, entityTypeId) {
  const clientOptions =
    locationId && locationId !== 'global'
      ? {apiEndpoint: `${locationId}-dialogflow.googleapis.com`}
      : {};
  const client = new EntityTypesClient(clientOptions);

  try {
    const parent = `projects/${projectId}/locations/${locationId}/agents/${agentId}`;
    const entityTypes = [
      `projects/${projectId}/locations/${locationId}/agents/${agentId}/entityTypes/${entityTypeId}`,
    ];
    const entityTypesContentInline = true;

    const request = {
      parent,
      entityTypes,
      entityTypesContentInline,
    };

    // ExportEntityTypes initiates a long-running operation
    const [operation] = await client.exportEntityTypes(request);
    const [response] = await operation.promise();

    console.log('Exported entity types successfully.');
    console.log(JSON.stringify(response, null, 2));
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Resource not found (projectId=${projectId}, locationId=${locationId}, agentId=${agentId}, entityTypeId=${entityTypeId}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument (projectId=${projectId}, locationId=${locationId}, agentId=${agentId}, entityTypeId=${entityTypeId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied (projectId=${projectId}, locationId=${locationId}, agentId=${agentId}, entityTypeId=${entityTypeId}): ${err.message}`);
    } else {
      console.error(`error: Export failed (projectId=${projectId}, locationId=${locationId}, agentId=${agentId}, entityTypeId=${entityTypeId}): ${err.message || err}`);
    }
    throw err;
  }
}

module.exports = { exportEntityTypes };
// [END dialogflow_v3beta1_entitytypes_export_entity_types]