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

// [START jobs_v4beta1_companyservice_company_delete]

const {CompanyServiceClient} = require('@google-cloud/talent');
const {status} = require('@grpc/grpc-js');

const client = new CompanyServiceClient();

/**
 * Use the deleteCompany method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} tenantId - The ID of the tenant containing the company.
 * @param {string} companyId - The server-generated ID of the company to delete.
 */
async function deleteCompany(projectId, tenantId, companyId) {
  try {
    const name = `projects/${projectId}/tenants/${tenantId}/companies/${companyId}`;
    const request = {
      name,
    };

    // Ensure the target company has no active jobs before requesting deletion.
    await client.deleteCompany(request);
    console.log(`Deleted company: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
      return;
    }
    console.error(
      `Error: DeleteCompany request failed for company ${companyId} in tenant ${tenantId} and project ${projectId}: ${err.message}`
    );
  }
}

// [END jobs_v4beta1_companyservice_company_delete]

module.exports = { deleteCompany };