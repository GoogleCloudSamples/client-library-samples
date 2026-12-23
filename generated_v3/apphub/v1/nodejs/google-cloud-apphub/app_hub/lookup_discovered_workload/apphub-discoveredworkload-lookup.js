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

// [START apphub_v1_apphub_lookup_discovered_workload]
'use strict';

const {AppHubClient} = require('@google-cloud/apphub');

const client = new AppHubClient();

/**
 * Looks up a discovered workload in App Hub by compute resource URI.
 *
 * @param {string} projectId - Google Cloud project ID of the host project.
 * @param {string} locationId - Google Cloud location where the discovered workload is hosted (for example, 'us-central1').
 * @param {string} uri - Resource URI of the underlying compute resource.
 */
async function lookupDiscoveredWorkload(projectId, locationId, uri) {
  const parent = `projects/${projectId}/locations/${locationId}`;
  const request = {
    parent,
    uri,
  };

  try {
    const [response] = await client.lookupDiscoveredWorkload(request);
    const workload = response.discoveredWorkload;
    if (workload) {
      console.log(`Resource ID: ${workload.name}`);
      if (workload.workloadProperties && workload.workloadProperties.gcpProject) {
        console.log(`GCP Project: ${workload.workloadProperties.gcpProject}`);
      }
      if (workload.workloadProperties && workload.workloadProperties.location) {
        console.log(`Location: ${workload.workloadProperties.location}`);
      }
      if (workload.workloadReference && workload.workloadReference.uri) {
        console.log(`URI: ${workload.workloadReference.uri}`);
      }
    }
  } catch (err) {
    console.error(
      `error: failed to look up discovered workload for project=${projectId} location=${locationId} uri=${uri}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { lookupDiscoveredWorkload };
// [END apphub_v1_apphub_lookup_discovered_workload]