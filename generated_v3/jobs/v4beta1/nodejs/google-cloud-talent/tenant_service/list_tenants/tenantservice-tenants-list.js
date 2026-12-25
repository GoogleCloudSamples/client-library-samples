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

// [START jobs_v4beta1_tenantservice_tenants_list]

const {TenantServiceClient} = require('@google-cloud/talent');
const {status} = require('@grpc/grpc-js');

const client = new TenantServiceClient();

/**
 * Lists tenants for a given project.
 *
 * @param {string} projectId - The Google Cloud project ID.
 */
async function listTenants(projectId) {
  try {
    const parent = `projects/${projectId}`;
    const request = {
      parent,
    };

    const [tenants] = await client.listTenants(request);
    for (const tenant of tenants) {
      console.log(`Tenant name: ${tenant.name}`);
      console.log(`External ID: ${tenant.externalId}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: ListTenants request failed for project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END jobs_v4beta1_tenantservice_tenants_list]

module.exports = { listTenants };