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

// [START saasservicemgmt_v1beta1_saasdeployments_unitoperation_update]
'use strict';

const {SaasDeploymentsClient} = require('@google-cloud/saasservicemgmt');

const client = new SaasDeploymentsClient();

/**
 * Updates the specified SaaS deployment unit operation.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or location for the SaaS deployment.
 * @param {string} unitOperationId - The ID of the unit operation to update.
 */
async function updateUnitOperation(projectId, locationId, unitOperationId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/unitOperations/${unitOperationId}`;
    const [existing] = await client.getUnitOperation({name});

    const unitOperation = {
      name,
      unit: existing.unit,
      labels: {
        env: 'staging',
      },
    };
    const updateMask = {
      paths: ['labels'],
    };

    const request = {
      unitOperation,
      updateMask,
    };

    const [response] = await client.updateUnitOperation(request);
    console.log(`Updated unit operation: ${response.name}`);
    if (response.state !== undefined) {
      console.log(`State: ${response.state}`);
    }
    if (response.uid) {
      console.log(`UID: ${response.uid}`);
    }
    if (response.unit) {
      console.log(`Unit: ${response.unit}`);
    }
  } catch (err) {
    console.error(
      `error: Failed to update unit operation ${unitOperationId} in project ${projectId}, location ${locationId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { updateUnitOperation };
// [END saasservicemgmt_v1beta1_saasdeployments_unitoperation_update]