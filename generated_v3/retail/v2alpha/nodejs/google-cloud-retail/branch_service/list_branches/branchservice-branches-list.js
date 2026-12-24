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

// [START retail_v2alpha_branchservice_branches_list]

const {BranchServiceClient} = require('@google-cloud/retail').v2alpha;
const {status} = require('@grpc/grpc-js');

const client = new BranchServiceClient();

/**
 * Lists branches for a given catalog.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location ID.
 * @param {string} catalogId - The catalog ID, typically 'default_catalog'.
 */
async function listBranches(projectId, locationId, catalogId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/catalogs/${catalogId}`;

    const [response] = await client.listBranches({parent});

    if (response.branches && response.branches.length > 0) {
      for (const branch of response.branches) {
        console.log(`Branch: ${branch.name}`);
      }
    } else {
      console.log('No branches found.');
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the catalog exists and the ID is correct: ${err.message}`
      );
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(
        `Error: Check that the caller has sufficient permissions: ${err.message}`
      );
    } else {
      console.error(
        `Error: ListBranches request failed for catalog ${catalogId} in location ${locationId} and project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END retail_v2alpha_branchservice_branches_list]

module.exports = {listBranches};