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

// [START sqladmin_v1beta4_sqlconnectservice_resolve_connect_settings]
'use strict';

const {SqlConnectServiceClient} = require('@google-cloud/sql');

const client = new SqlConnectServiceClient({fallback: true});

/**
 * Resolves connect settings for a Cloud SQL instance using its DNS name.
 *
 * @param {string} locationId - The Google Cloud region where the Cloud SQL instance is located (for example, 'us-central1').
 * @param {string} dnsName - The server-generated DNS name of the Cloud SQL instance to resolve connect settings for.
 */
async function resolveConnectSettings(locationId, dnsName) {
  try {
    const request = {
      dnsName,
      location: locationId,
    };

    console.log(`Resolving connect settings in region ${locationId} for ${dnsName}...`);
    const [response] = await client.resolveConnectSettings(request);

    console.log(`Successfully resolved connect settings for DNS name: ${response.dnsName}`);
    if (response.backendType) {
      console.log(`Backend type: ${response.backendType}`);
    }
    if (response.ipAddresses && response.ipAddresses.length > 0) {
      for (const ipMapping of response.ipAddresses) {
        console.log(`IP address: ${ipMapping.ipAddress} (${ipMapping.type})`);
      }
    }
  } catch (err) {
    console.error(`error: failed to resolve connect settings for locationId=${locationId}, dnsName=${dnsName}: ${err.message}`);
    throw err;
  }
}

module.exports = { resolveConnectSettings };
// [END sqladmin_v1beta4_sqlconnectservice_resolve_connect_settings]