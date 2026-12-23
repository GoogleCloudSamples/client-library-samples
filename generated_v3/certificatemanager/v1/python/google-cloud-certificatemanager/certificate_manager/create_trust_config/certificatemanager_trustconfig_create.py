# Copyright 2026 Google LLC
#
# Licensed under the Apache License, Version 2.0 (the "License");
# you may not use this file except in compliance with the License.
# You may obtain a copy of the License at
#
#     http://www.apache.org/licenses/LICENSE-2.0
#
# Unless required by applicable law or agreed to in writing, software
# distributed under the License is distributed on an "AS IS" BASIS,
# WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
# See the License for the specific language governing permissions and
# limitations under the License.

# [START certificatemanager_v1_certificatemanager_trustconfig_create]
import sys

from google.api_core import exceptions
from google.cloud import certificate_manager_v1


def create_trust_config(
    project_id: str, location_id: str, trust_config_id: str
) -> None:
    """Creates a TrustConfig resource using Certificate Manager.

    Args:
        project_id: The Google Cloud project ID (for example,
          'example-project-id').
        location_id: The Google Cloud location (for example, 'global').
        trust_config_id: Identifier for the TrustConfig (for example,
          'example-trust-config').
    """
    client = certificate_manager_v1.CertificateManagerClient()

    parent = f"projects/{project_id}/locations/{location_id}"

    # Certificate Manager requires at least one trust store or allowlisted certificate
    pem_certificate = (
        "-----BEGIN CERTIFICATE-----\n"
        "MIIDCzCCAfOgAwIBAgIUWHf137u1I5M2HQ5AW3c1lksdyEswDQYJKoZIhvcNAQEL\n"
        "BQAwFTETMBEGA1UEAwwKZXhhbXBsZS1jYTAeFw0yNjExMjExODU1NTBaFw0zNjEx\n"
        "MTgxODU1NTBaMBUxEzARBgNVBAMMCmV4YW1wbGUtY2EwggEiMA0GCSqGSIb3DQEB\n"
        "AQUAA4IBDwAwggEKAoIBAQC7KVNq35EqKLiS3VZkegLKkFRyaD4HKzkshkxVp3or\n"
        "W51yjZO4Sy+MvRJZ/+F9F63PjIHTYDrBr3gtgXnd+295bBZrXtDHlyZpWpsiyxxJ\n"
        "1Fba+gTA6ZCWarmr7P3XAP9byfHfApB5aV8+T/ZrT3za1ZPKtXOGby+i0g6csRE3\n"
        "PFktWlmmceKAP+XuCwBRJVTIyaopLRVVL2FWm6dsQYwZkaOr8GyvvNkZaym9pa6K\n"
        "PD73liAfVZrVbW3cm4YtFa3q1oqhBaQ9oeaZnfCWScay1bY1xfWsGEavv8pzpwb9\n"
        "9fzFi81eWOOo77acqfYiHYQxkxBvLTy0t+Qs9WljNpG3AgMBAAGjUzBRMB0GA1Ud\n"
        "DgQWBBTBrCzHPs7kj8hqTol1eV2XGgw7pjAfBgNVHSMEGDAWgBTBrCzHPs7kj8hq\n"
        "Tol1eV2XGgw7pjAPBgNVHRMBAf8EBTADAQH/MA0GCSqGSIb3DQEBCwUAA4IBAQAm\n"
        "qSsW6o17PiHiIDGg23D08kUkp5wHmWSd6zhsqyBk5RZsGm+d6didJFTtOScOw22a\n"
        "jblLlyEIToaGKfFxI6IJ4svgnjHmDNIScCL4f+8dornijN3aLD2rFxQVDUT3fgYX\n"
        "eMiOJD82O+zjv0KU2UVLX0VEPTfFwCLeTSykG9MBC2Hmc7J7eSsY7Pv9xHg0U2ID\n"
        "pUk1zUxUASNsP+8hhn0S8bXY3XujMZA9g5nQmwRuvWmBN3LBz1V2r9KXzXQkTkqS\n"
        "DmQd80i2/E/kHriS5DklQPe/bAaqQfO7wibmmiN/gT5TGHrAagQV1p1eqOZsBkIH\n"
        "fmgAGq9pLDschPVKrRIY\n"
        "-----END CERTIFICATE-----\n"
    )

    trust_anchor = certificate_manager_v1.TrustConfig.TrustAnchor(
        pem_certificate=pem_certificate
    )
    trust_store = certificate_manager_v1.TrustConfig.TrustStore(
        trust_anchors=[trust_anchor]
    )
    trust_config = certificate_manager_v1.TrustConfig(
        description="Trust configuration for mutual TLS",
        trust_stores=[trust_store],
    )

    try:
        operation = client.create_trust_config(
            parent=parent,
            trust_config_id=trust_config_id,
            trust_config=trust_config,
        )
        # Wait for the long-running operation to complete
        response = operation.result()
        print(f"Created trust config: {response.name}")
        print(f"Create time: {response.create_time}")
        print(f"Description: {response.description}")
    except exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to create trust config {trust_config_id} in "
            f"project {project_id} location {location_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END certificatemanager_v1_certificatemanager_trustconfig_create]