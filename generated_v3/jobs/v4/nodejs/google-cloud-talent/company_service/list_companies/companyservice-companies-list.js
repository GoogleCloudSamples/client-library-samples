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

// [START jobs_v4_companyservice_companies_list]

const {CompanyServiceClient} = require('@google-cloud/talent');
const {status} = require('@grpc/grpc-js');

const client = new CompanyServiceClient();

/**
 * Use the listCompanies method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} tenantId - The tenant identifier.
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
        `Error: Verify that the parent tenant exists and the identifier is correct: ${err.message}`
      );
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(
        `Error: Ensure that the caller has sufficient permissions: ${err.message}`
      );
    } else {
      console.error(
        `Error: ListCompanies request failed for tenant ${tenantId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END jobs_v4_companyservice_companies_list]

module.exports = { listCompanies };