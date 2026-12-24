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

// [START sqladmin_v1beta4_sqltiersservice_list]
'use strict';

const {SqlTiersServiceClient} = require('@google-cloud/sql');

const client = new SqlTiersServiceClient({fallback: 'rest'});

/**
 * Lists all available service tiers for a Google Cloud project.
 *
 * @param {string} projectId - The Google Cloud project ID.
 */
async function list(projectId) {
  try {
    // Prepare the request to retrieve service tiers available in the project
    const request = {
      project: projectId,
    };

    const [response] = await client.list(request);

    if (response.items && response.items.length > 0) {
      for (const tier of response.items) {
        console.log(`Tier: ${tier.tier}, RAM: ${tier.RAM ?? tier.ram} bytes`);
      }
    } else {
      console.log('No service tiers found for the project.');
    }
  } catch (err) {
    console.error(`error: failed to list service tiers for project ${projectId}: ${err.message}`);
    throw err;
  }
}

module.exports = { list };
// [END sqladmin_v1beta4_sqltiersservice_list]