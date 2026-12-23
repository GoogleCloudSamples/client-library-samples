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

// [START jobs_v4beta1_companyservice_companies_list]

const {CompanyServiceClient} = require('@google-cloud/talent');
const {status} = require('@grpc/grpc-js');

const client = new CompanyServiceClient();

/**
 * Use the listCompanies method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} tenantId - The server-generated ID of the tenant under which companies are listed, retrieved from an existing tenant.
 */
async function listCompanies(projectId, tenantId) {
  try {
    const parent = `projects/${projectId}/tenants/${tenantId}`;
    const request = {
      parent,
    };

    const [companies] = await client.listCompanies(request);

    for (const company of companies) {
      console.log(`Company name: ${company.name}`);
      console.log(`Display name: ${company.displayName}`);
      console.log(`External ID: ${company.externalId}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: ListCompanies request failed for tenant ${tenantId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END jobs_v4beta1_companyservice_companies_list]

module.exports = { listCompanies };