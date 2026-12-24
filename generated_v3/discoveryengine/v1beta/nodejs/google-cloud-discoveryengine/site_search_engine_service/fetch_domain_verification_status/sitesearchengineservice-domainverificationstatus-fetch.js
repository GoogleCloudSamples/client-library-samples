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

// [START discoveryengine_v1beta_sitesearchengineservice_fetch_domain_verification_status]
'use strict';

const {SiteSearchEngineServiceClient} = require('@google-cloud/discoveryengine').v1beta;
const {status} = require('@grpc/grpc-js');

/**
 * Fetches the domain verification status for target sites in a site search engine.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'global')
 * @param {string} collectionId - ID of the Collection (for example, 'default_collection')
 * @param {string} dataStoreId - ID of the DataStore (for example, 'example-datastore-id')
 */
async function fetchDomainVerificationStatus(projectId, locationId, collectionId, dataStoreId) {
  const client = new SiteSearchEngineServiceClient({
    apiEndpoint:
      locationId === 'global'
        ? 'discoveryengine.googleapis.com'
        : `${locationId}-discoveryengine.googleapis.com`,
  });

  try {
    const siteSearchEngine = `projects/${projectId}/locations/${locationId}/collections/${collectionId}/dataStores/${dataStoreId}/siteSearchEngine`;

    const request = {
      siteSearchEngine,
    };

    const [targetSites] = await client.fetchDomainVerificationStatus(request);

    console.log(`Fetched verification status for ${targetSites.length} target sites.`);
    for (const site of targetSites) {
      console.log(`Target site: ${site.name}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: resource not found for project=${projectId} location=${locationId} collection=${collectionId} dataStore=${dataStoreId}: ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: invalid argument for project=${projectId} location=${locationId} collection=${collectionId} dataStore=${dataStoreId}: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied for project=${projectId} location=${locationId} collection=${collectionId} dataStore=${dataStoreId}: ${err.message}`);
    } else {
      console.error(`error: API operation failed (code=${err.code}) for project=${projectId} location=${locationId} collection=${collectionId} dataStore=${dataStoreId}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { fetchDomainVerificationStatus };
// [END discoveryengine_v1beta_sitesearchengineservice_fetch_domain_verification_status]