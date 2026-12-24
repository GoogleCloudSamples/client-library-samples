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

// [START infra-manager_v1_config_export_preview_result]
'use strict';

const {ConfigClient} = require('@google-cloud/config');
const {status} = require('@grpc/grpc-js');

const client = new ConfigClient();

/**
 * Exports the plan binary and JSON signed URLs for a completed Infrastructure Manager preview.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region where the preview is located (for example, 'us-central1').
 * @param {string} previewId - The ID of an existing Preview resource that has completed execution.
 */
async function exportPreviewResult(projectId, locationId, previewId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/previews/${previewId}`;

    const [response] = await client.exportPreviewResult({
      parent,
    });

    console.log('Exported preview result successfully.');
    if (response.result?.binarySignedUri) {
      console.log(`Binary signed URI: ${response.result.binarySignedUri}`);
    }
    if (response.result?.jsonSignedUri) {
      console.log(`JSON signed URI: ${response.result.jsonSignedUri}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Preview resource was not found (projectId=${projectId}, locationId=${locationId}, previewId=${previewId}): ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: Preview is not in an exportable state (projectId=${projectId}, locationId=${locationId}, previewId=${previewId}): ${err.message}`);
    } else {
      console.error(`error: Failed to export preview result (projectId=${projectId}, locationId=${locationId}, previewId=${previewId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { exportPreviewResult };
// [END infra-manager_v1_config_export_preview_result]