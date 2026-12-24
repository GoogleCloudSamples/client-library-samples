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

// [START discoveryengine_v1_sitesearchengineservice_fetch_domain_verification_status]
'use strict';

const {SiteSearchEngineServiceClient} = require('@google-cloud/discoveryengine');
const {status} = require('@grpc/grpc-js');

const client = new SiteSearchEngineServiceClient();

/**
 * Fetches domain verification status for target sites in a Discovery Engine data store.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location ID (for example, 'global').
 * @param {string} collectionId - The ID of the Collection (for example, 'default_collection').
 * @param {string} dataStoreId - The ID of the DataStore with basic site search enabled.
 */
async function fetchDomainVerificationStatus(projectId, locationId, collectionId, dataStoreId) {
  try {
    // Construct the site search engine resource name.
    // FetchDomainVerificationStatus requires a data store in the BASIC_SITE_SEARCH state.
    const siteSearchEngine = `projects/${projectId}/locations/${locationId}/collections/${collectionId}/dataStores/${dataStoreId}/siteSearchEngine`;

    const request = {
      siteSearchEngine,
    };

    const [targetSites] = await client.fetchDomainVerificationStatus(request);

    console.log(`Fetched verification status for ${targetSites.length} target site(s):`);
    for (const site of targetSites) {
      const verificationState = site.siteVerificationInfo
        ? site.siteVerificationInfo.siteVerificationState
        : 'UNKNOWN';
      console.log(`- Resource Name: ${site.name}`);
      console.log(`  URI Pattern: ${site.generatedUriPattern || site.providedUriPattern}`);
      console.log(`  Verification State: ${verificationState}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `error: Resource not found (projectId=${projectId}, locationId=${locationId}, collectionId=${collectionId}, dataStoreId=${dataStoreId}): ${err.message}`
      );
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(
        `error: Precondition failed (projectId=${projectId}, locationId=${locationId}, collectionId=${collectionId}, dataStoreId=${dataStoreId}): ${err.message}`
      );
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(
        `error: Permission denied (projectId=${projectId}, locationId=${locationId}, collectionId=${collectionId}, dataStoreId=${dataStoreId}): ${err.message}`
      );
    } else {
      console.error(
        `error: Google API error (${err.code}) (projectId=${projectId}, locationId=${locationId}, collectionId=${collectionId}, dataStoreId=${dataStoreId}): ${err.message}`
      );
    }
    throw err;
  }
}

module.exports = { fetchDomainVerificationStatus };
// [END discoveryengine_v1_sitesearchengineservice_fetch_domain_verification_status]