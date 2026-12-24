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

// [START alloydb_v1beta_alloydbadmin_databases_list]
'use strict';

const {AlloyDBAdminClient} = require('@google-cloud/alloydb');

const client = new AlloyDBAdminClient();

/**
 * Lists databases in an AlloyDB cluster.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region of the AlloyDB cluster.
 * @param {string} clusterId - The ID of the AlloyDB cluster whose databases are to be listed.
 */
async function listDatabases(projectId, locationId, clusterId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/clusters/${clusterId}`;

    const [databases] = await client.listDatabases({parent});

    for (const database of databases) {
      console.log(`Database: ${database.name}`);
    }
  } catch (err) {
    console.error(
      `error: failed to list databases for project=${projectId} location=${locationId} cluster=${clusterId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { listDatabases };
// [END alloydb_v1beta_alloydbadmin_databases_list]