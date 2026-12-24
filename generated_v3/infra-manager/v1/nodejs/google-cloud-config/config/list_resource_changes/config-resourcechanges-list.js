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

// [START infra-manager_v1_config_resourcechanges_list]
'use strict';

const {ConfigClient} = require('@google-cloud/config');

const client = new ConfigClient();

/**
 * Lists resource changes for a preview.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region where the preview is located (for example, 'us-central1').
 * @param {string} previewId - The user-specified or server-generated identifier of the Preview.
 */
async function listResourceChanges(projectId, locationId, previewId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/previews/${previewId}`;

    const [resourceChanges] = await client.listResourceChanges({
      parent,
    });

    for (const resourceChange of resourceChanges) {
      console.log(`Resource change: ${resourceChange.name}`);
      console.log(`Intent: ${resourceChange.intent}`);
      if (resourceChange.terraformInfo) {
        console.log(`Address: ${resourceChange.terraformInfo.address}`);
      }
    }
  } catch (err) {
    console.error(
      `error: listResourceChanges failed for project=${projectId}, location=${locationId}, preview=${previewId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { listResourceChanges };
// [END infra-manager_v1_config_resourcechanges_list]