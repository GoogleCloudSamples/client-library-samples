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

// [START saasservicemgmt_v1beta1_saasdeployments_unitkind_create]
'use strict';

const {SaasDeploymentsClient} = require('@google-cloud/saasservicemgmt');
const {status} = require('@grpc/grpc-js');

const client = new SaasDeploymentsClient();

/**
 * Creates a UnitKind in the specified project and location.
 *
 * @param {string} unitKindId - Caller-chosen ID for the new UnitKind.
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or location ID.
 * @param {string} saasId - The ID of the Saas resource that defines the product.
 */
async function createUnitKind(unitKindId, projectId, locationId, saasId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;
    const unitKind = {
      saas: `projects/${projectId}/locations/${locationId}/saas/${saasId}`,
    };

    const request = {
      parent,
      unitKindId,
      unitKind,
    };

    const [response] = await client.createUnitKind(request);

    console.log(`Created UnitKind: ${response.name}`);
    console.log(`Saas: ${response.saas}`);
    console.log(`UID: ${response.uid}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(`error: UnitKind already exists (projectId=${projectId}, locationId=${locationId}, unitKindId=${unitKindId}, saasId=${saasId}): ${err.message}`);
    } else if (err.code) {
      console.error(`error: Google API error code ${err.code} (projectId=${projectId}, locationId=${locationId}, unitKindId=${unitKindId}, saasId=${saasId}): ${err.message}`);
    } else {
      console.error(`error: Unexpected error (projectId=${projectId}, locationId=${locationId}, unitKindId=${unitKindId}, saasId=${saasId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { createUnitKind };
// [END saasservicemgmt_v1beta1_saasdeployments_unitkind_create]