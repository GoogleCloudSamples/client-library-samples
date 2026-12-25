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

// [START tpu_v2alpha1_tpu_guestattributes_get]
'use strict';

const {v2alpha1} = require('@google-cloud/tpu');
const {status} = require('@grpc/grpc-js');

const client = new v2alpha1.TpuClient();

/**
 * Retrieves guest attributes for a TPU node.
 *
 * @param {string} projectId - The ID of the Google Cloud project hosting the TPU node.
 * @param {string} locationId - The Google Cloud zone or location where the TPU node is located (for example, 'us-central1-a').
 * @param {string} nodeId - The caller-specified identifier of the TPU node.
 */
async function getGuestAttributes(projectId, locationId, nodeId) {
  const name = `projects/${projectId}/locations/${locationId}/nodes/${nodeId}`;

  try {
    const request = {
      name,
    };

    const [response] = await client.getGuestAttributes(request);

    console.log(`Retrieved guest attributes for node: ${name}`);
    console.log(`Guest attributes count: ${response.guestAttributes ? response.guestAttributes.length : 0}`);
    if (response.guestAttributes) {
      for (const guestAttribute of response.guestAttributes) {
        console.log(`Query Path: ${guestAttribute.queryPath}`);
        if (guestAttribute.queryValue && guestAttribute.queryValue.items) {
          for (const item of guestAttribute.queryValue.items) {
            console.log(`  Namespace: ${item.namespace}, Key: ${item.key}, Value: ${item.value}`);
          }
        }
      }
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: TPU node or guest attributes not found for ${name}: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied when accessing TPU node ${name}: ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument provided for TPU node ${name}: ${err.message}`);
    } else {
      console.error(`error: Failed to get guest attributes for TPU node ${name}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { getGuestAttributes };
// [END tpu_v2alpha1_tpu_guestattributes_get]