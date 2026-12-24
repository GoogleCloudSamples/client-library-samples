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

// [START retail_v2alpha_branchservice_branch_get]

const {BranchServiceClient} = require('@google-cloud/retail').v2alpha;
const {status} = require('@grpc/grpc-js');

const client = new BranchServiceClient();

/**
 * Retrieves a branch from a Retail catalog.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location ID. For the Retail API, this is typically 'global'.
 * @param {string} catalogId - The Retail catalog ID. The default catalog is typically 'default_catalog'.
 * @param {string} branchId - The branch ID. Catalogs contain three branches ('0', '1', and '2'), or 'default_branch' can be used to retrieve the catalog default branch.
 */
async function getBranch(projectId, locationId, catalogId, branchId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/catalogs/${catalogId}/branches/${branchId}`;

    const request = {
      name,
    };

    const [branch] = await client.getBranch(request);

    console.log(`Branch name: ${branch.name}`);
    console.log(`Display name: ${branch.displayName}`);
    console.log(`Is default: ${branch.isDefault}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: GetBranch request failed for branch ${branchId} in catalog ${catalogId}, location ${locationId}, project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END retail_v2alpha_branchservice_branch_get]

module.exports = {getBranch};