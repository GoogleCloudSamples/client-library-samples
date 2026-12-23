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

# [START networksecurity_v1alpha1_dnsthreatdetectorservice_dnsthreatdetector_get]
import sys

import google.api_core.exceptions
from google.cloud import network_security_v1alpha1

client = network_security_v1alpha1.DnsThreatDetectorServiceClient()


def get_dns_threat_detector(
    project_id: str, location_id: str, dns_threat_detector_id: str
) -> None:
    """Retrieves a DNS threat detector.

    Args:
        project_id: The Google Cloud project ID where the DNS threat detector resides.
        location_id: The location where the DNS threat detector is hosted (for example, 'global').
        dns_threat_detector_id: The ID of the DNS threat detector to retrieve.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"dnsThreatDetectors/{dns_threat_detector_id}"
    )

    try:
        response = client.get_dns_threat_detector(name=name)
        print(f"Retrieved DNS threat detector: {response.name}")
        print(f"Create time: {response.create_time}")
        print(f"Provider: {response.provider}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to get DNS threat detector (project_id={project_id}, "
            f"location_id={location_id}, dns_threat_detector_id={dns_threat_detector_id}): {error}",
            file=sys.stderr,
        )
        raise
# [END networksecurity_v1alpha1_dnsthreatdetectorservice_dnsthreatdetector_get]