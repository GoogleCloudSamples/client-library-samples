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

// [START infra-manager_v1_config_previews_list]
'use strict';

const {ConfigClient} = require('@google-cloud/config');
const {status} = require('@grpc/grpc-js');

/**
 * Lists Infrastructure Manager previews in a given project and location.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 */
async function listPreviews(projectId, locationId) {
  const client = new ConfigClient();

  try {
    const parent = `projects/${projectId}/locations/${locationId}`;

    const request = {
      parent,
    };

    const [previews] = await client.listPreviews(request);
    for (const preview of previews) {
      console.log(`Preview Name: ${preview.name}`);
      if (preview.createTime && preview.createTime.seconds) {
        const createDate = new Date(Number(preview.createTime.seconds) * 1000).toISOString();
        console.log(`Create Time: ${createDate}`);
      }
      console.log(`State: ${preview.state}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: resource not found for project=${projectId}, location=${locationId}: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied for project=${projectId}, location=${locationId}: ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: invalid argument for project=${projectId}, location=${locationId}: ${err.message}`);
    } else {
      console.error(`error: listPreviews failed for project=${projectId}, location=${locationId} [${err.code}]: ${err.message}`);
    }
    throw err;
  } finally {
    await client.close();
  }
}

module.exports = listPreviews;
module.exports.listPreviews = listPreviews;
// [END infra-manager_v1_config_previews_list]