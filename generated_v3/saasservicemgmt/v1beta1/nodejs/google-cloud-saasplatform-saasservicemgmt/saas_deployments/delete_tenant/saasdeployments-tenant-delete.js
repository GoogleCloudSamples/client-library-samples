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

// [START saasservicemgmt_v1beta1_saasdeployments_tenant_delete]
'use strict';

const {SaasDeploymentsClient} = require('@google-cloud/saasservicemgmt');
const {status} = require('@grpc/grpc-js');

const client = new SaasDeploymentsClient();

/**
 * Deletes a SaaS tenant.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location (region) of the tenant.
 * @param {string} tenantId - The identifier of the tenant to delete.
 */
async function deleteTenant(projectId, locationId, tenantId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/tenants/${tenantId}`;
    const request = {
      name,
    };

    await client.deleteTenant(request);

    console.log(`Deleted tenant: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `error: tenant not found for project=${projectId} location=${locationId} tenant=${tenantId}: ${err.message}`
      );
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(
        `error: precondition failed deleting tenant for project=${projectId} location=${locationId} tenant=${tenantId}: ${err.message}`
      );
    } else {
      console.error(
        `error: failed to delete tenant for project=${projectId} location=${locationId} tenant=${tenantId}: ${err.message}`
      );
    }
    throw err;
  }
}

module.exports = { deleteTenant };
// [END saasservicemgmt_v1beta1_saasdeployments_tenant_delete]