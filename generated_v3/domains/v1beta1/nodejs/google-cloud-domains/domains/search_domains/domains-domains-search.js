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

// [START domains_v1beta1_domains_domains_search]
'use strict';

const {DomainsClient} = require('@google-cloud/domains').v1beta1;

/**
 * Searches for available domains and provides registration parameters.
 *
 * @param {string} projectId The Google Cloud project ID.
 * @param {string} locationId The Google Cloud location ID. Must be 'global'.
 */
async function searchDomains(projectId, locationId) {
  const client = new DomainsClient();

  try {
    const location = `projects/${projectId}/locations/${locationId}`;
    const query = 'example-cloud-domains-search-query.com';

    const request = {
      location,
      query,
    };

    const [response] = await client.searchDomains(request);
    for (const result of response.registerParameters || []) {
      console.log(`Domain name: ${result.domainName}`);
      console.log(`Availability: ${result.availability}`);
    }
  } catch (err) {
    console.error(
      `error: searchDomains failed for project=${projectId} location=${locationId}: ${err.message}`
    );
    throw err;
  } finally {
    await client.close();
  }
}

module.exports = {searchDomains};
// [END domains_v1beta1_domains_domains_search]