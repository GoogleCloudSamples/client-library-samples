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

// [START jobs_v4beta1_companyservice_company_get]

const {CompanyServiceClient} = require('@google-cloud/talent');
const {status} = require('@grpc/grpc-js');

const client = new CompanyServiceClient();

/**
 * Use the getCompany method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} tenantId - The ID of the tenant. Sourced from an existing tenant resource.
 * @param {string} companyId - The server-generated ID of the company to retrieve.
 */
async function getCompany(projectId, tenantId, companyId) {
  try {
    const name = `projects/${projectId}/tenants/${tenantId}/companies/${companyId}`;
    const request = {
      name,
    };

    const [company] = await client.getCompany(request);

    console.log(`Company name: ${company.name}`);
    console.log(`Display name: ${company.displayName}`);
    console.log(`External ID: ${company.externalId}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: GetCompany request failed for company ${companyId} under tenant ${tenantId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END jobs_v4beta1_companyservice_company_get]

module.exports = { getCompany };