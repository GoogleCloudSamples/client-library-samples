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

// [START apihub_v1_apihub_specs_list]
'use strict';

const {ApiHubClient} = require('@google-cloud/apihub');
const {status} = require('@grpc/grpc-js');

const client = new ApiHubClient();

/**
 * Use the listSpecs method
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the ApiHub instance is located (for example, 'us-central1').
 * @param {string} apiId - The ID of an existing API resource in ApiHub (caller-chosen or server-generated during API creation).
 * @param {string} versionId - The ID of an existing Version within the API resource (caller-chosen or server-generated during version creation).
 */
async function listSpecs(projectId, locationId, apiId, versionId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/apis/${apiId}/versions/${versionId}`;

    const request = {
      parent,
    };

    const [specs] = await client.listSpecs(request);

    for (const spec of specs) {
      console.log(`Spec: ${spec.name}`);
      console.log(`Display Name: ${spec.displayName}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Parent resource not found: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`Permission denied: ${err.message}`);
    } else {
      console.error(`Failed to list specs: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { listSpecs };
// [END apihub_v1_apihub_specs_list]