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

// [START jobs_v4_companyservice_company_create]

const {CompanyServiceClient} = require('@google-cloud/talent');
const {status} = require('@grpc/grpc-js');

const client = new CompanyServiceClient();

/**
 * Use the createCompany method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} tenantId - The tenant ID under which the company is created, sourced from an existing tenant.
 */
async function createCompany(projectId, tenantId) {
  try {
    const parent = `projects/${projectId}/tenants/${tenantId}`;
    const company = {
      displayName: 'Talent Corp',
      externalId: 'corp1001',
    };

    const [response] = await client.createCompany({
      parent,
      company,
    });

    console.log(`Created company: ${response.name}`);
    console.log(`Display name: ${response.displayName}`);
    console.log(`External ID: ${response.externalId}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(
        `Error: Verify that the external ID is unique within the tenant: ${err.message}`
      );
    } else {
      console.error(
        `Error: CreateCompany request failed for tenant ${tenantId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END jobs_v4_companyservice_company_create]

module.exports = { createCompany };