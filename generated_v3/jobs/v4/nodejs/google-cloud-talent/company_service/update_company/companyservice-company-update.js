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

// [START jobs_v4_companyservice_company_update]

const {CompanyServiceClient} = require('@google-cloud/talent');
const {status} = require('@grpc/grpc-js');

const client = new CompanyServiceClient();

/**
 * Use the updateCompany method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} tenantId - The ID of the tenant under which the company was created.
 * @param {string} companyId - The server-generated ID of the company to update; read from an existing Company resource.
 */
async function updateCompany(projectId, tenantId, companyId) {
  try {
    const company = {
      name: `projects/${projectId}/tenants/${tenantId}/companies/${companyId}`,
      displayName: 'Updated Example Company Name',
    };
    const updateMask = {
      paths: ['display_name'],
    };

    const request = {
      company,
      updateMask,
    };

    const [response] = await client.updateCompany(request);
    console.log(`Updated company: ${response.name}`);
    console.log(`Display name: ${response.displayName}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: UpdateCompany request failed for company ${companyId} under tenant ${tenantId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END jobs_v4_companyservice_company_update]

module.exports = { updateCompany };