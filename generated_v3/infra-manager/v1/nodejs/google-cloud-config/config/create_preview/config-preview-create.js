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

// [START infra-manager_v1_config_preview_create]

const {ConfigClient} = require('@google-cloud/config');
const {status} = require('@grpc/grpc-js');

const client = new ConfigClient();

/**
 * Use the createPreview method
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'sample-project-123').
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1').
 * @param {string} previewId - The user-specified identifier for the preview. It is caller-chosen. If omitted, the server generates a unique ID.
 * @param {string} serviceAccountId - The identifier or email of an existing Service Account to be used when previewing resources.
 * @param {string} gcsSourceUri - The Google Cloud Storage URI of the Terraform configuration blueprint.
 */
async function createPreview(projectId, locationId, previewId, serviceAccountId, gcsSourceUri) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;
    const preview = {
      serviceAccount: `projects/${projectId}/serviceAccounts/${serviceAccountId}`,
      terraformBlueprint: {
        gcsSource: gcsSourceUri,
      },
    };

    const request = {
      parent,
      previewId,
      preview,
    };

    const [operation] = await client.createPreview(request);
    const [response] = await operation.promise();

    console.log(`Created preview: ${response.name}`);
    console.log(`Preview state: ${response.state}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(
        `Error: Verify that the preview ID is unique: ${err.message}`
      );
      return;
    }
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Verify that the project, location, service account, and storage object exist: ${err.message}`
      );
      return;
    }
    console.error(
      `Error: CreatePreview request failed for preview ${previewId} in location ${locationId} and project ${projectId}: ${err.message}`
    );
  }
}

// [END infra-manager_v1_config_preview_create]

module.exports = { createPreview };