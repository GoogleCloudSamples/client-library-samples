// Copyright 2026 Google LLC
//
// Licensed under the Apache License, Version 2.0 (the "License");
// you may not use this file except in compliance with the License.
// You may obtain a copy of the License at
//
//     http://www.apache.org/licenses/LICENSE-2.0
//
// Unless required by applicable law or agreed to in writing, software
// distributed under the License is distributed on an "AS IS" BASIS,
// WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
// See the License for the specific language governing permissions and
// limitations under the License.

package com.google.cloud.domains.v1;

// [START domains_v1_domains_retrieve_register_parameters]
import com.google.cloud.domains.v1.DomainsClient;
import com.google.cloud.domains.v1.RegisterParameters;
import com.google.cloud.domains.v1.RetrieveRegisterParametersRequest;
import com.google.cloud.domains.v1.RetrieveRegisterParametersResponse;
import com.google.type.Money;
import java.io.IOException;

public class RetrieveRegisterParameters {

  public static void main(String[] args) throws IOException {
    String projectId = System.getenv().getOrDefault("GOOGLE_CLOUD_PROJECT", "example-project-id");
    String locationId = "global";
    // Use an available domain name to query registration parameters.
    String domainName = "example-" + System.currentTimeMillis() + ".com";

    if (args.length > 0) {
      projectId = args[0];
    }
    if (args.length > 1) {
      locationId = args[1];
    }
    if (args.length > 2) {
      domainName = args[2];
    }

    retrieveRegisterParameters(projectId, locationId, domainName);
  }

  public static void retrieveRegisterParameters(
      String projectId, String locationId, String domainName) throws IOException {
    String location = String.format("projects/%s/locations/%s", projectId, locationId);

    try (DomainsClient client = DomainsClient.create()) {
      RetrieveRegisterParametersRequest request =
          RetrieveRegisterParametersRequest.newBuilder()
              .setLocation(location)
              .setDomainName(domainName)
              .build();

      RetrieveRegisterParametersResponse response = client.retrieveRegisterParameters(request);
      RegisterParameters registerParameters = response.getRegisterParameters();

      System.out.println("Domain: " + registerParameters.getDomainName());
      System.out.println("Availability: " + registerParameters.getAvailability());

      String yearlyPrice = "N/A";
      if (registerParameters.hasYearlyPrice()) {
        Money price = registerParameters.getYearlyPrice();
        if (price.getNanos() > 0) {
          yearlyPrice =
              String.format(
                  "%d.%02d %s",
                  price.getUnits(), price.getNanos() / 10_000_000, price.getCurrencyCode());
        } else {
          yearlyPrice = String.format("%d %s", price.getUnits(), price.getCurrencyCode());
        }
      }
      System.out.println("Yearly price: " + yearlyPrice);
    }
  }
}
// [END domains_v1_domains_retrieve_register_parameters]