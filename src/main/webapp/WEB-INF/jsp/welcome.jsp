<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Company Management - Accueil</title>

    <!-- Bootstrap 5 CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <!-- Font Awesome pour les icônes -->
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
    <!-- Google Fonts -->
    <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;500;600;700&display=swap" rel="stylesheet">

    <style>
        body {
            font-family: 'Poppins', sans-serif;
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            min-height: 100vh;
            margin: 0;
        }

        .navbar-brand {
            font-weight: 700;
            font-size: 1.5rem;
        }

        .welcome-header {
            background: rgba(255, 255, 255, 0.95);
            backdrop-filter: blur(10px);
            border-radius: 20px;
            padding: 3rem;
            margin: 2rem 0;
            box-shadow: 0 20px 40px rgba(0,0,0,0.1);
        }

        .feature-card {
            background: white;
            border-radius: 15px;
            padding: 2rem;
            margin: 1rem 0;
            box-shadow: 0 10px 30px rgba(0,0,0,0.1);
            transition: transform 0.3s ease, box-shadow 0.3s ease;
            border: none;
            height: 100%;
        }

        .feature-card:hover {
            transform: translateY(-10px);
            box-shadow: 0 20px 40px rgba(0,0,0,0.2);
        }

        .feature-icon {
            font-size: 3rem;
            margin-bottom: 1rem;
            color: #667eea;
        }

        .btn-custom {
            background: linear-gradient(45deg, #667eea, #764ba2);
            border: none;
            border-radius: 25px;
            padding: 12px 30px;
            font-weight: 600;
            transition: transform 0.2s ease;
        }

        .btn-custom:hover {
            transform: scale(1.05);
            background: linear-gradient(45deg, #764ba2, #667eea);
        }

        .stats-card {
            background: rgba(255, 255, 255, 0.9);
            border-radius: 10px;
            padding: 1.5rem;
            margin: 0.5rem;
            text-align: center;
        }

        .stats-number {
            font-size: 2.5rem;
            font-weight: 700;
            color: #667eea;
        }

        .stats-label {
            font-size: 0.9rem;
            color: #666;
            text-transform: uppercase;
            letter-spacing: 1px;
        }

        .user-info {
            background: rgba(255, 255, 255, 0.9);
            border-radius: 10px;
            padding: 1rem;
            margin-top: 1rem;
        }
    </style>
</head>
<body>

    <!-- Navigation -->
    <nav class="navbar navbar-expand-lg navbar-dark bg-transparent">
        <div class="container">
            <a class="navbar-brand" href="#">
                <i class="fas fa-building me-2"></i>
                Company Management
            </a>

            <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav">
                <span class="navbar-toggler-icon"></span>
            </button>

            <div class="collapse navbar-collapse" id="navbarNav">
                <ul class="navbar-nav ms-auto">
                    <li class="nav-item">
                        <a class="nav-link active" href="${pageContext.request.contextPath}/welcome">
                            <i class="fas fa-home me-1"></i>Accueil
                        </a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link" href="${pageContext.request.contextPath}/products">
                            <i class="fas fa-box me-1"></i>Produits
                        </a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link" href="${pageContext.request.contextPath}/purchases">
                            <i class="fas fa-shopping-cart me-1"></i>Achats
                        </a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link" href="${pageContext.request.contextPath}/sales">
                            <i class="fas fa-chart-line me-1"></i>Ventes
                        </a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link" href="${pageContext.request.contextPath}/logout">
                            <i class="fas fa-sign-out-alt me-1"></i>Déconnexion
                        </a>
                    </li>
                </ul>
            </div>
        </div>
    </nav>

    <!-- Main Content -->
    <div class="container-fluid">
        <!-- Welcome Header -->
        <div class="welcome-header">
            <div class="row align-items-center">
                <div class="col-lg-8">
                    <h1 class="display-4 fw-bold text-primary mb-3">
                        <i class="fas fa-rocket me-3"></i>
                        Bienvenue dans Company Management
                    </h1>
                    <p class="lead text-muted mb-4">
                        Gérez efficacement vos produits, achats et ventes avec notre plateforme moderne et intuitive.
                    </p>
                    <div class="d-flex gap-3">
                        <a href="${pageContext.request.contextPath}/products?action=add" class="btn btn-custom">
                            <i class="fas fa-plus me-2"></i>Ajouter un Produit
                        </a>
                        <a href="${pageContext.request.contextPath}/products" class="btn btn-outline-primary">
                            <i class="fas fa-eye me-2"></i>Voir les Produits
                        </a>
                    </div>
                </div>
                <div class="col-lg-4 text-center">
                    <i class="fas fa-chart-pie feature-icon"></i>
                    <p class="text-muted">Tableau de bord interactif</p>
                </div>
            </div>
        </div>

        <!-- Statistics Row -->
        <div class="row mb-4">
            <div class="col-md-4">
                <div class="stats-card">
                    <div class="stats-number">
                        <i class="fas fa-box text-primary"></i>
                        <span id="productCount">--</span>
                    </div>
                    <div class="stats-label">Produits</div>
                </div>
            </div>
            <div class="col-md-4">
                <div class="stats-card">
                    <div class="stats-number">
                        <i class="fas fa-shopping-cart text-success"></i>
                        <span id="purchaseCount">--</span>
                    </div>
                    <div class="stats-label">Achats</div>
                </div>
            </div>
            <div class="col-md-4">
                <div class="stats-card">
                    <div class="stats-number">
                        <i class="fas fa-chart-line text-warning"></i>
                        <span id="saleCount">--</span>
                    </div>
                    <div class="stats-label">Ventes</div>
                </div>
            </div>
        </div>

        <!-- Features Grid -->
        <div class="row">
            <div class="col-lg-4 col-md-6">
                <div class="feature-card">
                    <div class="text-center">
                        <i class="fas fa-box feature-icon"></i>
                        <h4 class="fw-bold mb-3">Gestion des Produits</h4>
                        <p class="text-muted mb-4">
                            Créez, modifiez et suivez votre inventaire de produits.
                            Gérez les stocks et les références facilement.
                        </p>
                        <div class="d-grid gap-2">
                            <a href="${pageContext.request.contextPath}/products" class="btn btn-primary">
                                <i class="fas fa-list me-2"></i>Voir Produits
                            </a>
                            <a href="${pageContext.request.contextPath}/products?action=add" class="btn btn-outline-primary">
                                <i class="fas fa-plus me-2"></i>Ajouter Produit
                            </a>
                        </div>
                    </div>
                </div>
            </div>

            <div class="col-lg-4 col-md-6">
                <div class="feature-card">
                    <div class="text-center">
                        <i class="fas fa-shopping-cart feature-icon"></i>
                        <h4 class="fw-bold mb-3">Gestion des Achats</h4>
                        <p class="text-muted mb-4">
                            Enregistrez vos achats et mettez à jour automatiquement
                            les stocks de vos produits.
                        </p>
                        <div class="d-grid gap-2">
                            <a href="${pageContext.request.contextPath}/purchases" class="btn btn-success">
                                <i class="fas fa-list me-2"></i>Voir Achats
                            </a>
                            <a href="${pageContext.request.contextPath}/purchases?action=add" class="btn btn-outline-success">
                                <i class="fas fa-plus me-2"></i>Nouvel Achat
                            </a>
                        </div>
                    </div>
                </div>
            </div>

            <div class="col-lg-4 col-md-6">
                <div class="feature-card">
                    <div class="text-center">
                        <i class="fas fa-chart-line feature-icon"></i>
                        <h4 class="fw-bold mb-3">Gestion des Ventes</h4>
                        <p class="text-muted mb-4">
                            Gérez vos ventes et contrôlez automatiquement
                            la disponibilité des stocks.
                        </p>
                        <div class="d-grid gap-2">
                            <a href="${pageContext.request.contextPath}/sales" class="btn btn-warning">
                                <i class="fas fa-list me-2"></i>Voir Ventes
                            </a>
                            <a href="${pageContext.request.contextPath}/sales?action=add" class="btn btn-outline-warning">
                                <i class="fas fa-plus me-2"></i>Nouvelle Vente
                            </a>
                        </div>
                    </div>
                </div>
            </div>
        </div>

        <!-- User Info -->
        <div class="row mt-4">
            <div class="col-12">
                <div class="user-info">
                    <div class="row align-items-center">
                        <div class="col-md-8">
                            <h5 class="mb-1">
                                <i class="fas fa-user-circle me-2 text-primary"></i>
                                Session active
                            </h5>
                            <p class="text-muted mb-0">
                                Connecté en tant que: <strong>${sessionScope.account.username}</strong>
                            </p>
                        </div>
                        <div class="col-md-4 text-end">
                            <small class="text-muted">
                                <i class="fas fa-clock me-1"></i>
                                Dernière connexion: <%= new java.text.SimpleDateFormat("dd/MM/yyyy HH:mm").format(new java.util.Date()) %>
                            </small>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </div>

    <!-- Bootstrap JS -->
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>

    <!-- Custom JavaScript for statistics -->
    <script>
        // Function to load statistics
        async function loadStatistics() {
            try {
                // Load products count
                const productsResponse = await fetch('${pageContext.request.contextPath}/api/products/count');
                if (productsResponse.ok) {
                    const productCount = await productsResponse.text();
                    document.getElementById('productCount').textContent = productCount;
                }

                // Load purchases count
                const purchasesResponse = await fetch('${pageContext.request.contextPath}/api/purchases/count');
                if (purchasesResponse.ok) {
                    const purchaseCount = await purchasesResponse.text();
                    document.getElementById('purchaseCount').textContent = purchaseCount;
                }

                // Load sales count
                const salesResponse = await fetch('${pageContext.request.contextPath}/api/sales/count');
                if (salesResponse.ok) {
                    const saleCount = await salesResponse.text();
                    document.getElementById('saleCount').textContent = saleCount;
                }
            } catch (error) {
                console.log('Statistics not available yet');
                // Set default values
                document.getElementById('productCount').textContent = '0';
                document.getElementById('purchaseCount').textContent = '0';
                document.getElementById('saleCount').textContent = '0';
            }
        }

        // Load statistics on page load
        document.addEventListener('DOMContentLoaded', loadStatistics);

        // Add smooth scrolling to anchor links
        document.querySelectorAll('a[href^="#"]').forEach(anchor => {
            anchor.addEventListener('click', function (e) {
                e.preventDefault();
                const target = document.querySelector(this.getAttribute('href'));
                if (target) {
                    target.scrollIntoView({
                        behavior: 'smooth'
                    });
                }
            });
        });
    </script>

</body>
</html>