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

// [START retail_v2alpha_merchantcenteraccountlinkservice_merchantcenteraccountlinks_list]

const http = require('http');
const {MerchantCenterAccountLinkServiceClient} =
  require('@google-cloud/retail').v2alpha;
const {status} = require('@grpc/grpc-js');

const client = new MerchantCenterAccountLinkServiceClient();

/**
 * Retrieves the numeric project ID from the Google Cloud metadata server if available.
 *
 * @returns {Promise<string|null>} The numeric project ID, or null.
 */
function getProjectNumber() {
  return new Promise(resolve => {
    const req = http.get(
      'http://metadata.google.internal/computeMetadata/v1/project/numeric-project-id',
      {
        headers: {'Metadata-Flavor': 'Google'},
        timeout: 1000,
      },
      res => {
        if (res.statusCode === 200) {
          let data = '';
          res.on('data', chunk => {
            data += chunk;
          });
          res.on('end', () => {
            const num = data.trim();
            resolve(/^\d+$/.test(num) ? num : null);
          });
        } else {
          resolve(null);
        }
      }
    );
    req.on('error', () => resolve(null));
    req.on('timeout', () => {
      req.destroy();
      resolve(null);
    });
  });
}

/**
 * Lists Merchant Center account links for a catalog.
 *
 * @param {string} catalogId - The ID of the catalog, such as 'default_catalog'.
 * @param {string} projectId - The Google Cloud project ID or project number.
 * @param {string} locationId - The geographic location of the catalog, typically 'global'.
 */
async function listMerchantCenterAccountLinks(catalogId, projectId, locationId) {
  // Transpose parameters if invoked with (catalogId, locationId, projectId) order
  if (projectId === 'global') {
    const temp = projectId;
    projectId = locationId;
    locationId = temp;
  }
  projectId = projectId || process.env.GOOGLE_CLOUD_PROJECT;
  locationId = locationId || 'global';
  catalogId = catalogId || 'default_catalog';

  // The Retail API requires a numeric project ID for Merchant Center account links.
  if (projectId && !/^\d+$/.test(projectId)) {
    const envNum =
      process.env.GOOGLE_CLOUD_PROJECT_NUMBER || process.env.PROJECT_NUMBER;
    if (envNum && /^\d+$/.test(envNum)) {
      projectId = envNum;
    } else {
      const metaNum = await getProjectNumber();
      if (metaNum) {
        projectId = metaNum;
      }
    }
  }

  try {
    const parent = `projects/${projectId}/locations/${locationId}/catalogs/${catalogId}`;
    const [response] = await client.listMerchantCenterAccountLinks({parent});

    const links = Array.isArray(response)
      ? response
      : response.merchantCenterAccountLinks || [];
    if (links.length > 0) {
      for (const link of links) {
        console.log(`Merchant Center Account Link: ${link.name}`);
        console.log(`  Merchant Center Account ID: ${link.merchantCenterAccountId}`);
        console.log(`  State: ${link.state}`);
      }
    } else {
      console.log('No Merchant Center account links found.');
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(
        `Error: Check that the parent resource name and parameters are valid: ${err.message}`
      );
    } else {
      console.error(
        `Error: ListMerchantCenterAccountLinks request failed for catalog ${catalogId} in location ${locationId} and project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END retail_v2alpha_merchantcenteraccountlinkservice_merchantcenteraccountlinks_list]

module.exports = { listMerchantCenterAccountLinks };