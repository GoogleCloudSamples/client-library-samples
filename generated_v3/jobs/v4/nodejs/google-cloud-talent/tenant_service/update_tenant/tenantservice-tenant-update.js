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

// [START jobs_v4_tenantservice_tenant_update]

const {TenantServiceClient} = require('@google-cloud/talent');
const {status} = require('@grpc/grpc-js');

const client = new TenantServiceClient();

/**
 * Use the updateTenant method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} tenantId - The server-generated tenant ID of an existing tenant, read from a previous CreateTenant or ListTenants call.
 */
async function updateTenant(projectId, tenantId) {
  try {
    const tenant = {
      name: `projects/${projectId}/tenants/${tenantId}`,
      externalId: 'updated_external_id',
    };
    const updateMask = {
      paths: ['external_id'],
    };

    const [response] = await client.updateTenant({
      tenant,
      updateMask,
    });

    console.log(`Updated tenant name: ${response.name}`);
    console.log(`Updated external ID: ${response.externalId}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the tenant exists and the tenant ID is correct: ${err.message}`
      );
      return;
    }
    console.error(
      `Error: UpdateTenant request failed for tenant ${tenantId} in project ${projectId}: ${err.message}`
    );
  }
}

// [END jobs_v4_tenantservice_tenant_update]

module.exports = { updateTenant };