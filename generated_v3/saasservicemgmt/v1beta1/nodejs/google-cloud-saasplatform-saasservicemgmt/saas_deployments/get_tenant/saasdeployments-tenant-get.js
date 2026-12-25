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

// [START saasservicemgmt_v1beta1_saasdeployments_tenant_get]
'use strict';

const {v1beta1} = require('@google-cloud/saasservicemgmt');
const {status} = require('@grpc/grpc-js');

const client = new v1beta1.SaasDeploymentsClient();

/**
 * Retrieves a tenant resource from SaaS Service Management.
 *
 * @param {string} projectId - The Google Cloud project ID where the tenant resides.
 * @param {string} locationId - The Google Cloud region or location of the tenant.
 * @param {string} tenantId - The ID of the tenant to retrieve.
 */
async function getTenant(projectId, locationId, tenantId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/tenants/${tenantId}`;
    const [tenant] = await client.getTenant({name});

    console.log(`Retrieved tenant: ${tenant.name}`);
    if (tenant.createTime && tenant.createTime.seconds) {
      const createDate = new Date(Number(tenant.createTime.seconds) * 1000).toISOString();
      console.log(`Creation Date: ${createDate}`);
    }
    if (tenant.etag) {
      console.log(`Etag: ${tenant.etag}`);
    }
    if (tenant.saas) {
      console.log(`Saas: ${tenant.saas}`);
    }
    if (tenant.uid) {
      console.log(`UID: ${tenant.uid}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `error: Tenant not found (projectId=${projectId}, locationId=${locationId}, tenantId=${tenantId}): ${err.message}`,
      );
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(
        `error: Permission denied (projectId=${projectId}, locationId=${locationId}, tenantId=${tenantId}): ${err.message}`,
      );
    } else {
      console.error(
        `error: RPC failed with code ${err.code} (projectId=${projectId}, locationId=${locationId}, tenantId=${tenantId}): ${err.message}`,
      );
    }
    throw err;
  }
}

module.exports = { getTenant };
// [END saasservicemgmt_v1beta1_saasdeployments_tenant_get]