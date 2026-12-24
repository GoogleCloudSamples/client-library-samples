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

# [START networksecurity_v1alpha1_dnsthreatdetectorservice_dnsthreatdetector_create]
import sys

import google.api_core.exceptions
from google.cloud import network_security_v1alpha1


def create_dns_threat_detector(
    project_id: str, location_id: str, dns_threat_detector_id: str
) -> None:
    """Creates a DNS threat detector resource.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The location ID for the DNS threat detector.
        dns_threat_detector_id: The caller-chosen ID to assign to the DNS threat
            detector.
    """
    client = network_security_v1alpha1.DnsThreatDetectorServiceClient()

    dns_threat_detector = network_security_v1alpha1.DnsThreatDetector(
        provider=network_security_v1alpha1.DnsThreatDetector.Provider.INFOBLOX,
    )
    parent = f"projects/{project_id}/locations/{location_id}"

    try:
        response = client.create_dns_threat_detector(
            parent=parent,
            dns_threat_detector=dns_threat_detector,
            dns_threat_detector_id=dns_threat_detector_id,
        )
        print(f"Created DNS threat detector: {response.name}")
    except google.api_core.exceptions.AlreadyExists as e:
        print(
            f"Error: Check that the resource ID is unique: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            "Error: CreateDnsThreatDetector request failed for DNS threat"
            f" detector {dns_threat_detector_id} in location {location_id} and"
            f" project {project_id}: {e}",
            file=sys.stderr,
        )
# [END networksecurity_v1alpha1_dnsthreatdetectorservice_dnsthreatdetector_create]