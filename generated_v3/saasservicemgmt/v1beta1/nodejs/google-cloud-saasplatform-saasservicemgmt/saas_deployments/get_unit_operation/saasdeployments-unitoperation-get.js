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

// [START saasservicemgmt_v1beta1_saasdeployments_unitoperation_get]
'use strict';

const {SaasDeploymentsClient} = require('@google-cloud/saasservicemgmt');
const {status} = require('@grpc/grpc-js');

const client = new SaasDeploymentsClient();

/**
 * Retrieves a UnitOperation resource by project, location, and unit operation ID.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location or region for the UnitOperation.
 * @param {string} unitOperationId - The identifier of the unit operation.
 */
async function getUnitOperation(projectId, locationId, unitOperationId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/unitOperations/${unitOperationId}`;
    const [response] = await client.getUnitOperation({name});

    console.log(`Resource ID: ${response.name}`);
    if (response.createTime && response.createTime.seconds) {
      const createdAt = new Date(Number(response.createTime.seconds) * 1000).toISOString();
      console.log(`Creation Date: ${createdAt}`);
    }
    console.log(`State: ${response.state}`);
    console.log(`UID: ${response.uid}`);
    console.log(`Unit: ${response.unit}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Unit operation not found (project=${projectId}, location=${locationId}, unitOperationId=${unitOperationId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied (project=${projectId}, location=${locationId}, unitOperationId=${unitOperationId}): ${err.message}`);
    } else {
      console.error(`error: GetUnitOperation RPC failed with code ${err.code} (project=${projectId}, location=${locationId}, unitOperationId=${unitOperationId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { getUnitOperation };
// [END saasservicemgmt_v1beta1_saasdeployments_unitoperation_get]