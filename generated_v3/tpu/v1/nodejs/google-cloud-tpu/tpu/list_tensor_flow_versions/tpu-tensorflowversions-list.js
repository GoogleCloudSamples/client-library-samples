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

// [START tpu_v1_tpu_tensorflowversions_list]

const {TpuClient} = require('@google-cloud/tpu');
const {status} = require('@grpc/grpc-js');

const client = new TpuClient();

/**
 * Lists available TensorFlow versions for a Cloud TPU location.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location (zone or region) where TPU resources are available.
 */
async function listTensorFlowVersions(projectId, locationId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;

    const [versions] = await client.listTensorFlowVersions({parent});

    for (const version of versions) {
      console.log(`Version: ${version.version}`);
      console.log(`Resource Name: ${version.name}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the project and location exist and are correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: ListTensorFlowVersions request failed for location ${locationId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END tpu_v1_tpu_tensorflowversions_list]

module.exports = { listTensorFlowVersions };