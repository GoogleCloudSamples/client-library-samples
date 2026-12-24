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

package main

// [START appengine_v1_authorizeddomains_authorizeddomains_list]

import (
	"context"
	"errors"
	"fmt"
	"io"

	appengine "cloud.google.com/go/appengine/apiv1"
	"cloud.google.com/go/appengine/apiv1/appenginepb"
	"google.golang.org/api/iterator"
)

// listAuthorizedDomains retrieves authorized domains for the specified App Engine application.
func listAuthorizedDomains(ctx context.Context, w io.Writer, projectID string) error {
	parent := fmt.Sprintf("apps/%s", projectID)

	client, err := appengine.NewAuthorizedDomainsClient(ctx)
	if err != nil {
		return fmt.Errorf("creating authorized domains client: %w", err)
	}
	defer client.Close()

	req := &appenginepb.ListAuthorizedDomainsRequest{
		Parent: parent,
	}

	var count int
	it := client.ListAuthorizedDomains(ctx, req)
	for {
		domain, err := it.Next()
		if errors.Is(err, iterator.Done) {
			break
		}
		if err != nil {
			return fmt.Errorf("listing authorized domains for %q in project %q: %w", parent, projectID, err)
		}
		count++
		fmt.Fprintf(w, "Domain: %s (ID: %s)\n", domain.GetName(), domain.GetId())
	}

	if count == 0 {
		fmt.Fprintln(w, "No authorized domains found.")
	}

	return nil
}

// [END appengine_v1_authorizeddomains_authorizeddomains_list]