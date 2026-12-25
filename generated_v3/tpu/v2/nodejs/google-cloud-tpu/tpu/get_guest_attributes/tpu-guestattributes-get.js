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

// [START tpu_v2_tpu_guestattributes_get]
'use strict';

const {v2} = require('@google-cloud/tpu');
const {status} = require('@grpc/grpc-js');

const client = new v2.TpuClient();

/**
 * Use the getGuestAttributes method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location (region or zone) where the TPU node is located.
 * @param {string} nodeId - The TPU node identifier.
 * @param {string} queryPath - The guest attributes path to be queried, such as '/' for all namespaces or a specific namespace path.
 */
async function getGuestAttributes(projectId, locationId, nodeId, queryPath) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/nodes/${nodeId}`;

    const request = {
      name,
      queryPath,
    };

    const [response] = await client.getGuestAttributes(request);

    console.log(`Retrieved guest attributes for ${name}:`);
    for (const guestAttribute of response.guestAttributes || []) {
      console.log(`Path: ${guestAttribute.queryPath}`);
      const items = guestAttribute.queryValue?.items || [];
      for (const item of items) {
        console.log(`  ${item.namespace}/${item.key}: ${item.value}`);
      }
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: TPU node or guest attribute not found (projectId=${projectId}, locationId=${locationId}, nodeId=${nodeId}): ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: TPU node is not ready to return guest attributes (projectId=${projectId}, locationId=${locationId}, nodeId=${nodeId}): ${err.message}`);
    } else {
      console.error(`error: getGuestAttributes failed (projectId=${projectId}, locationId=${locationId}, nodeId=${nodeId}, code=${err.code}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { getGuestAttributes };
// [END tpu_v2_tpu_guestattributes_get]