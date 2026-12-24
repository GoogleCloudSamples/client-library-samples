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

// [START networkconnectivity_v1_internalrangeservice_internalrange_get]

const {InternalRangeServiceClient} = require('@google-cloud/network-connectivity');
const {status} = require('@grpc/grpc-js');

const client = new InternalRangeServiceClient();

/**
 * Use the getInternalRange method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location or region for the internal range.
 * @param {string} internalRangeId - The caller-specified or server-generated identifier of the internal range.
 */
async function getInternalRange(projectId, locationId, internalRangeId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/internalRanges/${internalRangeId}`;

    const [response] = await client.getInternalRange({name});

    console.log(`Internal range name: ${response.name}`);
    console.log(`IP CIDR range: ${response.ipCidrRange}`);
    console.log(`Network: ${response.network}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: GetInternalRange request failed for internal range ${internalRangeId} in location ${locationId} and project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END networkconnectivity_v1_internalrangeservice_internalrange_get]

module.exports = { getInternalRange };