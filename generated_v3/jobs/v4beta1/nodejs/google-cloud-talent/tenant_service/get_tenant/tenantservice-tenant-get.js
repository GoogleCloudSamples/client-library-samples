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

// [START jobs_v4beta1_tenantservice_tenant_get]

const {TenantServiceClient} = require('@google-cloud/talent');
const {status} = require('@grpc/grpc-js');

const client = new TenantServiceClient();

/**
 * Use the getTenant method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} tenantId - The server-generated ID of the tenant, obtained from a prior tenant creation or list operation.
 */
async function getTenant(projectId, tenantId) {
  try {
    const name = `projects/${projectId}/tenants/${tenantId}`;
    const request = {
      name,
    };

    const [tenant] = await client.getTenant(request);

    console.log(`Tenant Name: ${tenant.name}`);
    console.log(`External ID: ${tenant.externalId}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the tenant exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: GetTenant request failed for tenant ${tenantId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END jobs_v4beta1_tenantservice_tenant_get]

module.exports = { getTenant };