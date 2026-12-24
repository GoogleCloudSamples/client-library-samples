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

// [START infra-manager_v1_config_resourcechange_get]
'use strict';

const {ConfigClient} = require('@google-cloud/config');
const {status} = require('@grpc/grpc-js');

const client = new ConfigClient();

/**
 * Retrieves a resource change for an Infrastructure Manager preview.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the preview is located (for example, 'us-central1')
 * @param {string} previewId - ID of the Preview (for example, 'example-preview-id')
 * @param {string} resourceChangeId - ID of the ResourceChange (for example, 'example-resourcechange-id')
 */
async function getResourceChange(projectId, locationId, previewId, resourceChangeId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/previews/${previewId}/resourceChanges/${resourceChangeId}`;

    const [resourceChange] = await client.getResourceChange({name});

    console.log(`Resource ID: ${resourceChange.name}`);
    console.log(`Intent: ${resourceChange.intent}`);
    console.log(
      `Property Changes Count: ${
        resourceChange.propertyChanges ? resourceChange.propertyChanges.length : 0
      }`
    );
    if (resourceChange.terraformInfo) {
      console.log(`Terraform Address: ${resourceChange.terraformInfo.address}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `error: Resource change not found (projectId=${projectId}, locationId=${locationId}, previewId=${previewId}, resourceChangeId=${resourceChangeId}): ${err.message}`
      );
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(
        `error: Permission denied (projectId=${projectId}, locationId=${locationId}, previewId=${previewId}, resourceChangeId=${resourceChangeId}): ${err.message}`
      );
    } else {
      console.error(
        `error: RPC failed with status code ${err.code} (projectId=${projectId}, locationId=${locationId}, previewId=${previewId}, resourceChangeId=${resourceChangeId}): ${err.message}`
      );
    }
    throw err;
  }
}

module.exports = { getResourceChange };
// [END infra-manager_v1_config_resourcechange_get]