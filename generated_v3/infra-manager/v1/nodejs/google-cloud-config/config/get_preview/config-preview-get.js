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

// [START infra-manager_v1_config_preview_get]
'use strict';

const {ConfigClient} = require('@google-cloud/config');
const {status} = require('@grpc/grpc-js');

const client = new ConfigClient();

/**
 * Use the getPreview method
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} previewId - The ID of the preview to retrieve (user-provided or server-generated, for example, from an existing Preview).
 */
async function getPreview(projectId, locationId, previewId) {
  const name = `projects/${projectId}/locations/${locationId}/previews/${previewId}`;

  try {
    const [preview] = await client.getPreview({name});

    console.log(`Preview name: ${preview.name}`);
    console.log(`Preview state: ${preview.state}`);
    console.log(`Create time: ${preview.createTime?.seconds}`);
    return preview;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Preview resource not found: ${name}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`Permission denied accessing preview: ${name}`);
    } else {
      console.error(`Error retrieving preview: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { getPreview };
// [END infra-manager_v1_config_preview_get]