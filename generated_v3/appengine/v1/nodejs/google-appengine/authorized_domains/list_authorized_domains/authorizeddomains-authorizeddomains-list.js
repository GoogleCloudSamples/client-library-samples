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

// [START appengine_v1_authorizeddomains_authorizeddomains_list]

const {AuthorizedDomainsClient} = require('@google-cloud/appengine-admin');
const {status} = require('@grpc/grpc-js');

const client = new AuthorizedDomainsClient();

/**
 * Lists authorized domains for an App Engine application.
 *
 * @param {string} projectId - The ID of the Google Cloud project hosting the App Engine application.
 */
async function listAuthorizedDomains(projectId) {
  try {
    const parent = `apps/${projectId}`;
    const request = {
      parent,
    };

    const [domains] = await client.listAuthorizedDomains(request);
    if (domains.length === 0) {
      console.log(`No authorized domains found for ${parent}.`);
      return;
    }
    for (const domain of domains) {
      console.log(`Authorized domain: ${domain.name} (ID: ${domain.id})`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the App Engine application exists and the project ID is correct: ${err.message}`
      );
      return;
    }
    console.error(
      `Error: ListAuthorizedDomains request failed for application apps/${projectId}: ${err.message}`
    );
  }
}

// [END appengine_v1_authorizeddomains_authorizeddomains_list]

module.exports = { listAuthorizedDomains };