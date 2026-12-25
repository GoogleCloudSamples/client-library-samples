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

// [START infra-manager_v1_config_resourcedrift_get]
'use strict';

const {ConfigClient} = require('@google-cloud/config');
const {status} = require('@grpc/grpc-js');

const client = new ConfigClient();

/**
 * Retrieves details for a specific resource drift within an Infrastructure Manager preview.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the preview was executed (for example, 'us-central1')
 * @param {string} previewId - ID of the preview containing the resource drift (for example, 'example-preview-id')
 * @param {string} resourceDriftId - ID of the resource drift to retrieve (for example, 'example-resourcedrift-id')
 */
async function getResourceDrift(projectId, locationId, previewId, resourceDriftId) {
  // Construct the fully-qualified resource identifier for the drift.
  const name = `projects/${projectId}/locations/${locationId}/previews/${previewId}/resourceDrifts/${resourceDriftId}`;

  try {
    const request = {
      name,
    };

    const [resourceDrift] = await client.getResourceDrift(request);

    console.log(`Resource drift ID: ${resourceDrift.name}`);
    console.log(`Property drifts: ${resourceDrift.propertyDrifts ? resourceDrift.propertyDrifts.length : 0}`);
    if (resourceDrift.terraformInfo) {
      console.log(`Terraform address: ${resourceDrift.terraformInfo.address}`);
      console.log(`Terraform type: ${resourceDrift.terraformInfo.type}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Resource drift not found for project=${projectId} location=${locationId} preview=${previewId} resourceDrift=${resourceDriftId}: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied accessing resource drift for project=${projectId} location=${locationId} preview=${previewId} resourceDrift=${resourceDriftId}: ${err.message}`);
    } else {
      console.error(`error: Failed to retrieve resource drift for project=${projectId} location=${locationId} preview=${previewId} resourceDrift=${resourceDriftId}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { getResourceDrift };
// [END infra-manager_v1_config_resourcedrift_get]