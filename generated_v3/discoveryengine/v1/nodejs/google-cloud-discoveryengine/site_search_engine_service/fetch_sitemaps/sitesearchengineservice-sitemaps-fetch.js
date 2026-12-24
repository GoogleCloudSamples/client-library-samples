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

// [START discoveryengine_v1_sitesearchengineservice_fetch_sitemaps]
'use strict';

const {SiteSearchEngineServiceClient} = require('@google-cloud/discoveryengine');

/**
 * Fetches sitemaps associated with a target site search engine.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud location where the data store resides (for example, 'global')
 * @param {string} dataStoreId - ID of the DataStore holding the site search engine (for example, 'example-data-store-id')
 */
async function fetchSitemaps(projectId, locationId, dataStoreId) {
  const clientOptions =
    locationId && locationId !== 'global'
      ? {apiEndpoint: `${locationId}-discoveryengine.googleapis.com`}
      : {};
  const client = new SiteSearchEngineServiceClient(clientOptions);

  try {
    const parent = `projects/${projectId}/locations/${locationId}/dataStores/${dataStoreId}/siteSearchEngine`;

    const request = {
      parent,
    };

    const [response] = await client.fetchSitemaps(request);

    console.log('Fetched sitemaps successfully.');
    if (response.sitemapsMetadata && response.sitemapsMetadata.length > 0) {
      for (const metadata of response.sitemapsMetadata) {
        console.log(`Sitemap: ${metadata.sitemap?.uri || 'N/A'}`);
      }
    } else {
      console.log('No sitemaps found.');
    }
  } catch (err) {
    console.error(
      `error: fetchSitemaps failed (projectId=${projectId}, locationId=${locationId}, dataStoreId=${dataStoreId}): ${err.message}`
    );
    throw err;
  }
}

module.exports = { fetchSitemaps };
// [END discoveryengine_v1_sitesearchengineservice_fetch_sitemaps]